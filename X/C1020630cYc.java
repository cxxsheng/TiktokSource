package X;

import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.InsertOutOfRangeException;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.experiment.ReplaceDeDuplicateExperiment;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.data.FeedDataHandleReplaceDupFixExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheDuplicatesRequestExp;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.helper.FeedRequestEventData;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchModelV2$sendRequest$1;
import com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedNetRecoverManager;
import com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedRetryRequestManager;
import com.ss.android.ugc.aweme.feed.presenter.handler.FeedBasicInfoHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.FeedFetchListHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.FeedModelStatisticsHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.loadlatest.RecommendFeedLoadLatestHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FeedCacheLoadMoreHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.FirstFeedSplitLoadMoreHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.LoadMoreInnerHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.loadmore.RecommendFeedLoadMoreHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.monitor.FeedFetchMonitorManager;
import com.ss.android.ugc.aweme.feed.presenter.handler.partialrefresh.FeedParticalRefreshHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedDetailApiLoadHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedRefreshHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FirstFeedSplitRefreshHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FirstRefreshHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.NormalRefreshHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RearRefreshRequestHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromCacheHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshFromFetchListHandler;
import com.ss.android.ugc.aweme.feed.presenter.handler.refresh.RefreshListInnerHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.ActivityCardDataPreloadHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeAidLastResortHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeRecordGetTimeHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.BusinessExpandAnchorDataHandle;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.DataMonitorResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.EmptyDataHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheIndexReviseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedCacheResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedItemFailHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedLiveWatchHistoryResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedModelStatisticsResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedPrivacyFilterHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedResponseRevertBeforeHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FirstFeedSplitHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FirstFeedSplitSkipHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.FirstFeedStatHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandleDataResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlePartialRefreshHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandleRefreshCacheManagerHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.InjectQueryTypeResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.LogErrorHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.MobFeelGoodItemHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.MonitorDataResponseAfterHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.MonitorDataResponseBeforeHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.MusicCardPreloadHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.NotEmptyDataHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.PrefetchBootFeedResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.RealHandleDataResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.RemoveRedundantHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.SmartClientResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.SnapshotFeedResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.TopViewServiceResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.UpdateFollowStatusHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.UpdateLastFeedItemResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.VideoInfoResponseHandler;
import com.ss.android.ugc.aweme.feed.presenter.msghandler.dislike.FilterLocalDislikeHandler;
import com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterRecoveryManager;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import com.ss.android.ugc.aweme.handler.TetrisHandlerLogger;
import com.ss.android.ugc.aweme.mvp.PreCreator;
import com.ss.android.ugc.aweme.mvp.TetrisBaseListModel;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0cYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020630cYc extends AbstractC1022640cbr<C1020630cYc> implements InterfaceC1972907hM, InterfaceC1020700cYj, InterfaceC1020320cY7 {
    public final UpdateLastFeedItemResponseHandler A;
    public final Lazy B;
    public final int a;
    public final Fragment b;
    public final String c;
    public int d;
    public int e;
    public long f;
    public boolean g;
    public AbstractC1020580cYX h;
    public AbstractC1020990cZC i;
    public int j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2816m;
    public C1020670cYg n;
    public int o;
    public final FeedLoadCacheHandler p;
    public final RefreshFromCacheHandler q;
    public final FeedFetchListHandler r;
    public final FeedNetRecoverManager s;

    /* renamed from: t, reason: collision with root package name */
    public final FeedRetryRequestManager f2817t;
    public final FeedDisasterRecoveryManager u;
    public final FeedFetchMonitorManager v;
    public final PreCreator<List<InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc>>> w;
    public final FilterAwemeResponseHandler x;
    public final HandlerQueryTypeHandler y;
    public final NotEmptyDataHandler z;

    @Override // X.AbstractC1022640cbr
    public final boolean LJJIJL() {
        return this.g;
    }

    @Override // X.AbstractC1022640cbr
    public final int LJJJJIZL() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final TetrisHandlerLogger LJJII() {
        return new TetrisHandlerLogger(this.c);
    }

    @Override // X.AbstractC1022640cbr
    public final int LJJJ() {
        return this.A.getMCurrentFeedAdResponseCount();
    }

    @Override // X.AbstractC1022640cbr
    public final int LJJJIL() {
        return this.A.getMCurrentFeedResponseCount();
    }

    @Override // X.AbstractC1022640cbr
    public final FeedItemList LJJJJ() {
        return this.A.getMLastFeedItemList();
    }

    public final C1022650cbs LJJJJZ() {
        return this.q.getMRefreshCacheManager();
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final List<InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc>> LJJIIZ() {
        return (List) this.B.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            return feedItemList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            return feedItemList.isHasMore();
        }
        return false;
    }

    @Override // X.InterfaceC1020320cY7
    public final boolean LJII() {
        List<Aweme> items;
        FeedItemList data = getData();
        if (data != null && (items = data.getItems()) != null && !items.isEmpty()) {
            return false;
        }
        return true;
    }

    public final C1020670cYg LJJJJLL() {
        if (this.n == null) {
            synchronized (this) {
                if (this.n == null) {
                    this.n = new C1020670cYg();
                }
            }
        }
        C1020670cYg c1020670cYg = this.n;
        Intrinsics.checkNotNull(c1020670cYg);
        return c1020670cYg;
    }

    @Override // X.InterfaceC1020320cY7
    public final String LIZJ() {
        Integer numValueOf;
        List<Aweme> items;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_items_is_null_or_empty, result = ");
        FeedItemList data = getData();
        if (data != null && (items = data.getItems()) != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        FeedNetRecoverManager feedNetRecoverManager = this.s;
        C1020840cYx c1020840cYx = (C1020840cYx) feedNetRecoverManager.f.getValue();
        if (c1020840cYx != null) {
            InterfaceC1020910cZ4 interfaceC1020910cZ4 = c1020840cYx.b;
            if (interfaceC1020910cZ4 != null) {
                interfaceC1020910cZ4.Wh(c1020840cYx);
            }
            c1020840cYx.a = null;
            c1020840cYx.b = null;
        }
        C533500KpN.LIZIZ.removeObserver(feedNetRecoverManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final List<InterfaceC1020310cY6<AbstractC1020580cYX, C1020630cYc>> LJJIIJ() {
        RefreshListInnerHandler refreshListInnerHandler = new RefreshListInnerHandler();
        RefreshFromFetchListHandler refreshFromFetchListHandler = new RefreshFromFetchListHandler(this.a);
        refreshFromFetchListHandler.bind(this.r);
        refreshListInnerHandler.bind(new FirstFeedSplitRefreshHandler(), this.q, refreshFromFetchListHandler);
        TetrisBaseListModel.QueryTypeHandler queryTypeHandler = new TetrisBaseListModel.QueryTypeHandler(1);
        FeedRefreshHandler feedRefreshHandler = new FeedRefreshHandler();
        NormalRefreshHandler normalRefreshHandler = new NormalRefreshHandler();
        normalRefreshHandler.bind(refreshListInnerHandler);
        FirstRefreshHandler firstRefreshHandler = new FirstRefreshHandler();
        firstRefreshHandler.bind(refreshListInnerHandler, this.p);
        firstRefreshHandler.bind(new FeedDetailApiLoadHandler());
        feedRefreshHandler.bind(normalRefreshHandler, firstRefreshHandler, refreshListInnerHandler);
        queryTypeHandler.bind(feedRefreshHandler);
        TetrisBaseListModel.QueryTypeHandler queryTypeHandler2 = new TetrisBaseListModel.QueryTypeHandler(4);
        RecommendFeedLoadMoreHandler recommendFeedLoadMoreHandler = new RecommendFeedLoadMoreHandler();
        LoadMoreInnerHandler loadMoreInnerHandler = new LoadMoreInnerHandler(this.a);
        loadMoreInnerHandler.bind(this.r);
        recommendFeedLoadMoreHandler.bind(new FirstFeedSplitLoadMoreHandler(), new FeedCacheLoadMoreHandler(), loadMoreInnerHandler);
        queryTypeHandler2.bind(recommendFeedLoadMoreHandler);
        TetrisBaseListModel.QueryTypeHandler queryTypeHandler3 = new TetrisBaseListModel.QueryTypeHandler(2);
        RecommendFeedLoadLatestHandler recommendFeedLoadLatestHandler = new RecommendFeedLoadLatestHandler(this.a);
        recommendFeedLoadLatestHandler.bind(this.r);
        queryTypeHandler3.bind(recommendFeedLoadLatestHandler);
        FeedParticalRefreshHandler feedParticalRefreshHandler = new FeedParticalRefreshHandler();
        LoadMoreInnerHandler loadMoreInnerHandler2 = new LoadMoreInnerHandler(this.a);
        loadMoreInnerHandler2.bind(this.r);
        feedParticalRefreshHandler.bind(loadMoreInnerHandler2);
        RearRefreshRequestHandler rearRefreshRequestHandler = new RearRefreshRequestHandler();
        RefreshFromFetchListHandler refreshFromFetchListHandler2 = new RefreshFromFetchListHandler(this.a);
        refreshFromFetchListHandler2.bind(this.r);
        rearRefreshRequestHandler.bind(refreshFromFetchListHandler2);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1020310cY6[]{this.s.g.getValue(), this.f2817t.e.getValue(), this.u.c.getValue(), this.v.LIZ.getValue(), new FeedModelStatisticsHandler(), new FeedBasicInfoHandler(), queryTypeHandler, queryTypeHandler2, queryTypeHandler3, feedParticalRefreshHandler, rearRefreshRequestHandler});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc>> LJJJJZI() {
        TetrisHandlerGroup tetrisHandlerGroup = new TetrisHandlerGroup(true);
        FeedItemFailHandler feedItemFailHandler = new FeedItemFailHandler();
        feedItemFailHandler.bind(LJIIZILJ());
        HandleDataResponseHandler handleDataResponseHandler = new HandleDataResponseHandler();
        FeedModelStatisticsResponseHandler feedModelStatisticsResponseHandler = new FeedModelStatisticsResponseHandler();
        RealHandleDataResponseHandler realHandleDataResponseHandler = new RealHandleDataResponseHandler();
        NotEmptyDataHandler notEmptyDataHandler = this.z;
        AwemeShrinkHandler awemeShrinkHandler = new AwemeShrinkHandler();
        HandlerQueryTypeHandler handlerQueryTypeHandler = this.y;
        handlerQueryTypeHandler.bind(new HandlePartialRefreshHandler(), new HandleRefreshCacheManagerHandler());
        awemeShrinkHandler.bind(handlerQueryTypeHandler);
        notEmptyDataHandler.bind(new SmartClientResponseHandler(), this.x, new TopViewServiceResponseHandler(), awemeShrinkHandler);
        realHandleDataResponseHandler.bind(this.A, new InjectQueryTypeResponseHandler(), new DataMonitorResponseHandler(this.b), new VideoInfoResponseHandler(), notEmptyDataHandler, new EmptyDataHandler());
        feedModelStatisticsResponseHandler.bind(new FeedPrivacyFilterHandler(), new FirstFeedSplitHandler(), realHandleDataResponseHandler, new RemoveRedundantHandler());
        handleDataResponseHandler.bind(this.s.h.getValue(), this.f2817t.f.getValue(), this.u.d.getValue(), this.v.LIZIZ.getValue(), LJIILL(), feedModelStatisticsResponseHandler, new MobFeelGoodItemHandler(), new MonitorDataResponseAfterHandler(), new ActivityCardDataPreloadHandler(), new MusicCardPreloadHandler(), new BusinessExpandAnchorDataHandle(), LJIJJ());
        tetrisHandlerGroup.bind(feedItemFailHandler, handleDataResponseHandler);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1020310cY6[]{new FirstFeedStatHandler(), new FeedResponseRevertBeforeHandler(), new MonitorDataResponseBeforeHandler(), new FilterLocalDislikeHandler(), new AwemeRecordGetTimeHandler(), new AwemeAidLastResortHandler(), new UpdateFollowStatusHandler(), new FeedLiveWatchHistoryResponseHandler(), new FirstFeedSplitSkipHandler(false), new SnapshotFeedResponseHandler(), new FeedCacheResponseHandler(), new PrefetchBootFeedResponseHandler(), new FeedCacheIndexReviseHandler(), tetrisHandlerGroup, new LogErrorHandler(), new FirstFeedSplitSkipHandler(true)});
    }

    public final void LJJJLL(boolean z) {
        this.mIsNewDataEmpty = z;
    }

    @Override // X.AbstractC1022640cbr
    public final void LJJIJIL(C1022650cbs c1022650cbs) {
        this.q.bindRefreshCacheManager(c1022650cbs);
    }

    @Override // X.AbstractC1022640cbr
    public final void LJJJJL(boolean z) {
        this.z.setMCouldClear(z);
    }

    @Override // X.AbstractC1022640cbr
    public final C083V LJJIZ(DeleteParams deleteParams) {
        C083V c083vLIZ = C2124508Dw.LIZ(deleteParams, getItems(), this.mNotifyListeners);
        Intrinsics.checkNotNullExpressionValue(c083vLIZ, "delete(...)");
        return c083vLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1022640cbr
    public final List<Aweme> LJJJJI(Aweme aweme) {
        return this.x.getFilteredAwemeList((FeedItemList) this.mData, aweme);
    }

    @Override // X.C0G80
    public final void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (!CollectionUtils.isEmpty(null)) {
            this.y.setH(null);
        }
        super.clearNotifyListener(interfaceC410620Fwf);
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Object obj) {
        return C21629519e6.LIZIZ(getItems(), (Aweme) obj, this.mNotifyListeners);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            feedItemList.setItems(list);
        }
        if (this.mData == 0) {
            SplashAdLogger.INSERT.e(this.c, "setItems 插入时，mData是null，特殊处理topview");
        }
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final C1020750cYo<FeedItemList> LJJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1020750cYo<FeedItemList> c1020750cYoLIZIZ = C1020740cYn.LIZIZ(msg);
        Bundle bundle = c1020750cYoLIZIZ.LIZJ;
        if (bundle != null) {
            FragmentBundleDataDelegateKt.put(bundle, "resp_source", "net");
        }
        FeedRequestEventData feedRequestEventData = new FeedRequestEventData(this.h);
        feedRequestEventData.setCurrentIndex(getCurrentIndex());
        feedRequestEventData.setCurrentSize(getListCount());
        FeedRequestEventData.Companion.getClass();
        Bundle bundle2 = c1020750cYoLIZIZ.LIZJ;
        if (bundle2 != null) {
            FragmentBundleDataDelegateKt.put(bundle2, "feed_request_event_data", feedRequestEventData);
        }
        return c1020750cYoLIZIZ;
    }

    @Override // X.C0G80
    public final void resetLoadingStatus(Message message) {
        List<Aweme> items;
        if (C1020720cYl.LIZ(message)) {
            Lazy lazy = FeedCacheDuplicatesRequestExp.LIZ;
            FeedItemList data = getData();
            if (data != null) {
                items = data.getItems();
            } else {
                items = null;
            }
            if ((((Number) FeedCacheDuplicatesRequestExp.LIZ.getValue()).intValue() & 1) > 0 && FeedCacheDuplicatesRequestExp.LIZ(items)) {
                return;
            }
        }
        super.resetLoadingStatus(message);
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final void LJJIIZI(InterfaceC1020390cYE interfaceC1020390cYE) {
        AbstractC1020580cYX param = (AbstractC1020580cYX) interfaceC1020390cYE;
        Intrinsics.checkNotNullParameter(param, "param");
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRequest feedType=");
        sb.append(param.LIZIZ);
        sb.append(",_queryType=");
        sb.append(param.LIZ);
        sb.append(",pullType=");
        sb.append(param.LIZJ);
        sb.append(",smartClientType=");
        sb.append(param.LJFF);
        sb.append(",secID=");
        sb.append(param.LJIILL);
        c1240930iHw.i(str, StringBuilderCache.release(sb));
        this.h = param;
        this.w.LIZIZ(new RecommendFeedFetchModelV2$sendRequest$1(this));
        super.LJJIIZI(param);
    }

    public C1020630cYc(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = 6;
        this.b = fragment;
        this.c = "RecommendFeedFetchModelV2";
        this.g = true;
        this.p = new FeedLoadCacheHandler();
        this.q = new RefreshFromCacheHandler();
        this.r = new FeedFetchListHandler(fragment, 0);
        this.s = new FeedNetRecoverManager(this, fragment);
        this.f2817t = new FeedRetryRequestManager(this);
        this.u = new FeedDisasterRecoveryManager(this);
        this.v = new FeedFetchMonitorManager();
        this.w = new PreCreator<>();
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.0cYf
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                FeedModelStatisticsHelper.LIZIZ(this.a.mListQueryType, "homepage_hot", false);
            }
        });
        this.x = new FilterAwemeResponseHandler();
        this.y = new HandlerQueryTypeHandler();
        this.z = new NotEmptyDataHandler();
        this.A = new UpdateLastFeedItemResponseHandler();
        this.B = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 379));
    }

    @Override // X.AbstractC1022640cbr
    public final void LJJJJJ(InsertParam<Aweme> param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJJJJL(param, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r0v53, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.AbstractC1022640cbr
    public final InsertResult LJJJJJL(InsertParam<Aweme> param, boolean z) {
        Aweme aweme;
        InsertResult insertResult;
        AbstractFeedAdapter abstractFeedAdapter;
        BaseListFragmentPanel baseListFragmentPanel;
        AbstractFeedAdapter abstractFeedAdapter2;
        BaseListFragmentPanel baseListFragmentPanel2;
        List<Aweme> list;
        Aweme aweme2;
        int iIndexOf;
        Integer numValueOf;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(param, "param");
        List<Aweme> items = getItems();
        int i = param.position;
        List<Aweme> list2 = param.toInsertList;
        if (CollectionUtils.isEmpty(items)) {
            items = new ArrayList<>();
        }
        if (i >= 0) {
            Intrinsics.checkNotNull(items);
            if (i <= items.size()) {
                Intrinsics.checkNotNull(list2);
                items.addAll(i, list2);
                C1675550taw c1675550taw = C1675550taw.LIZ;
                Fragment fragment = this.b;
                c1675550taw.getClass();
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                List<Aweme> list3 = param.toInsertList;
                InterfaceC202373140i adapter = null;
                boolean z2 = false;
                if (list3 != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list3, 0);
                } else {
                    aweme = null;
                }
                if (!C780720Ud9.LJ(aweme, "homepage_hot") || (list = param.toInsertList) == null || ((list instanceof Collection) && list.isEmpty())) {
                    insertResult = null;
                } else {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme aweme4 = (Aweme) it.next();
                        C1675550taw.LIZ.getClass();
                        if (C1675550taw.LJII(aweme4)) {
                            C1675570tay c1675570tayLJI = C1675550taw.LJI(fragment, "homepage_hot");
                            if (c1675570tayLJI == null || (aweme2 = c1675570tayLJI.a) == null || (iIndexOf = items.indexOf(aweme2)) < 0 || (numValueOf = Integer.valueOf(iIndexOf + 1)) == null) {
                                break;
                            }
                            int iIntValue = numValueOf.intValue();
                            if (param.toInsertList.size() == 1) {
                                aweme3 = param.toInsertList.get(0);
                            } else {
                                aweme3 = null;
                            }
                            c1675550taw.getClass();
                            String strLJ = C1675550taw.LJ("homepage_hot", items, c1675570tayLJI, fragment, iIntValue, false, false, aweme3);
                            if (strLJ == null) {
                                insertResult = new InsertResult();
                                insertResult.LIZ = 0;
                            } else {
                                insertResult = new InsertResult();
                                insertResult.LIZ = 1;
                                insertResult.LIZIZ = strLJ;
                            }
                        }
                    }
                    insertResult = null;
                }
                if (items.size() == 1) {
                    if (CommonAdDataBaseUtils.LIZ(items.get(0))) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                        splashAdLogger.i(this.c, "新逻辑，第一个是topview数据，走单独插入逻辑");
                        if (this.mData == 0) {
                            splashAdLogger.i(this.c, "插入时，mData是null，特殊处理topview");
                            this.mData = new FeedItemList();
                        }
                        ((FeedItemList) this.mData).setItems(items);
                    } else if (z) {
                        if (this.mData == 0) {
                            SplashAdLogger.INSERT.i(this.c, "插入时，mData是null，特殊处理topview");
                            this.mData = new FeedItemList();
                        }
                        ((FeedItemList) this.mData).setItems(items);
                    } else {
                        setItems(items);
                    }
                }
                if (insertResult != null) {
                    for (Object obj : this.mNotifyListeners) {
                        if (obj instanceof C140Z) {
                            SplashAdLogger.INSERT.i(this.c, "插入操作后数据列表被频控策略过滤了部分数据，回调 setData 直接更新列表");
                            IBaseListFragmentPanel iBaseListFragmentPanelLl = ((C140Z) obj).Ll();
                            if ((iBaseListFragmentPanelLl instanceof BaseListFragmentPanel) && (baseListFragmentPanel2 = (BaseListFragmentPanel) iBaseListFragmentPanelLl) != null) {
                                adapter = baseListFragmentPanel2.getAdapter();
                            }
                            if ((adapter instanceof AbstractFeedAdapter) && (abstractFeedAdapter2 = (AbstractFeedAdapter) adapter) != null) {
                                abstractFeedAdapter2.setData(items);
                            }
                            return insertResult;
                        }
                    }
                    if (insertResult.getStatusCode() == 1) {
                        SplashAdLogger.INSERT.i(this.c, "插入的 aweme 被频控策略删除，不再回调 listener");
                        return insertResult;
                    }
                    if (insertResult.getStatusCode() == 0) {
                        for (Object obj2 : this.mNotifyListeners) {
                            if (obj2 instanceof C140Z) {
                                SplashAdLogger.INSERT.i(this.c, "插入操作后数据列表被频控策略过滤了部分数据，回调 setData 直接更新列表");
                                IBaseListFragmentPanel iBaseListFragmentPanelLl2 = ((C140Z) obj2).Ll();
                                if ((iBaseListFragmentPanelLl2 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelLl2) != null) {
                                    adapter = baseListFragmentPanel.getAdapter();
                                }
                                if ((adapter instanceof AbstractFeedAdapter) && (abstractFeedAdapter = (AbstractFeedAdapter) adapter) != null) {
                                    abstractFeedAdapter.setData(items);
                                }
                                return insertResult;
                            }
                        }
                    }
                }
                C21012084x c21012084x = new C21012084x(param, items);
                SplashAdLogger splashAdLogger2 = SplashAdLogger.INSERT;
                String str = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("执行listener;参数是 ");
                List<InterfaceC410620Fwf> list4 = this.mNotifyListeners;
                if (list4 != null && list4.size() != 0) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(' ');
                splashAdLogger2.i(str, StringBuilderCache.release(sb));
                List<InterfaceC410620Fwf> list5 = this.mNotifyListeners;
                if (list5 != null && list5.size() != 0) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                        if ((interfaceC410620Fwf instanceof InterfaceC1023640cdT) && interfaceC410620Fwf != null) {
                            SplashAdLogger splashAdLogger3 = SplashAdLogger.INSERT;
                            String str2 = this.c;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("执行 item ;listener is ");
                            sb2.append(interfaceC410620Fwf.getClass());
                            splashAdLogger3.i(str2, StringBuilderCache.release(sb2));
                            InterfaceC1023640cdT interfaceC1023640cdT = (InterfaceC1023640cdT) interfaceC410620Fwf;
                            if (!interfaceC1023640cdT.onItemInsertedNew(c21012084x)) {
                                interfaceC1023640cdT.onItemInserted(c21012084x.LIZJ, c21012084x.position);
                            }
                        }
                    }
                }
                return null;
            }
        }
        Intrinsics.checkNotNull(items);
        throw new InsertOutOfRangeException(i, items.size());
    }

    public static ArrayList LJJJJLI(ArrayList arrayList, int i, int i2) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        boolean zLIZ = ReplaceDeDuplicateExperiment.LIZ();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            String aid = ((Aweme) it.next()).getAid();
            if (aid != null) {
                str = aid;
            }
            arrayList2.add(str);
        }
        HashSet hashSet = new HashSet(arrayList2);
        int i3 = 0;
        if (!zLIZ) {
            if (hashSet.size() != arrayList.size()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Aweme aweme = (Aweme) next;
                    if (!hashSet.remove(aweme.getAid()) && (!aweme.isAd() || ((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.isEnableFilterSameVideo()))) {
                        String aid2 = aweme.getAid();
                        if (aid2 == null) {
                            aid2 = "";
                        }
                        arrayList3.add(aid2);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("duplicateAwemeIds : ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_replace_trace", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("status", "deDuplicated_items"), TuplesKt.to("message", StringBuilderCache.release(sb))), "com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchModelV2", "com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchModelV2", "deDuplicatedItems", "(Ljava/util/ArrayList;Ljava/util/List;II)Ljava/util/ArrayList;", "0");
                if (((Boolean) FeedDataHandleReplaceDupFixExp.LIZ.getValue()).booleanValue()) {
                    Iterator it3 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        if (CollectionsKt___CollectionsKt.contains(arrayList3, ((Aweme) next2).getAid()) && (i3 < i || i3 > i2)) {
                            it3.remove();
                        }
                        i3++;
                    }
                }
            }
            return arrayList;
        }
        if (hashSet.size() == arrayList.size()) {
            return arrayList;
        }
        Ensure.ensureNotReachHere(new Throwable(), "Replace_Error");
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next3 = it4.next();
            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
            Aweme aweme2 = (Aweme) next3;
            if (!CollectionsKt___CollectionsKt.contains(hashSet, aweme2.getAid()) && aweme2.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.isEnableFilterSameVideo()) {
                C938320aPr.LIZIZ.LIZJ(43, aweme2);
            }
            if (TypeIntrinsics.asMutableCollection(hashSet).remove(aweme2.getAid()) || (aweme2.isAd() && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || !awemeRawAdLIZIZ.isEnableFilterSameVideo()))) {
                arrayList4.add(aweme2);
            }
        }
        return arrayList4;
    }

    public static void LJJJLZIJ(String str, String str2, List list, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            jSONObject.put("message", str2);
            jSONObject.put("item_count", list.size());
            jSONObject.put("item_count_diff", i);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Aweme) it.next()).getAid());
            }
            jSONObject.put("cur_item_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            TrackerAttributionWrapper.LJ("aweme_replace_trace", "com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchModelV2", "com.ss.android.ugc.aweme.feed.presenter.RecommendFeedFetchModelV2", "traceReplaceItems", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "0", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.rec30", "tra1repite", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        ReplaceResult replaceResult = new ReplaceResult();
        try {
            if (newItemList.isEmpty()) {
                interfaceC999670c0o.LIZ(null, "empty list");
                replaceResult.LIZ = 101;
                replaceResult.LIZIZ = "empty list";
                return replaceResult;
            }
            List<Aweme> items = getItems();
            Intrinsics.checkNotNull(items);
            ArrayList arrayList = new ArrayList(items);
            if (arrayList.isEmpty()) {
                interfaceC999670c0o.LIZ(null, "current item list is empty");
                replaceResult.LIZ = 102;
                replaceResult.LIZIZ = "current item list is empty";
                return replaceResult;
            }
            int size = arrayList.size();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("beginIndex : ");
            sb.append(i);
            sb.append(" , endIndex : ");
            sb.append(i2);
            sb.append(" , currentItems size : ");
            sb.append(arrayList.size());
            sb.append(' ');
            LJJJLZIJ("start_replace", StringBuilderCache.release(sb), arrayList, 0);
            try {
                if (i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size() && i <= i2) {
                    int size2 = arrayList.size();
                    while (arrayList.size() > size2 - ((i2 - i) + 1)) {
                        arrayList.remove(i);
                    }
                    int i3 = 0;
                    for (Object obj : newItemList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(i3 + i, (Aweme) obj);
                        i3 = i4;
                    }
                    List<Aweme> items2 = getItems();
                    Intrinsics.checkNotNull(items2);
                    items2.clear();
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("currentItems size : ");
                        sb2.append(arrayList.size());
                        sb2.append(" , setting : ");
                        sb2.append(ReplaceDeDuplicateExperiment.LIZ());
                        LJJJLZIJ("before_deduplicate", StringBuilderCache.release(sb2), arrayList, arrayList.size() - size);
                        int size3 = arrayList.size();
                        arrayList = LJJJJLI(arrayList, i, i2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("currentItems size : ");
                        sb3.append(arrayList.size());
                        sb3.append(' ');
                        LJJJLZIJ("after_deduplicate", StringBuilderCache.release(sb3), arrayList, arrayList.size() - size3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.rec30", "repite", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    ReplaceResult replaceResultLIZLLL = C1675550taw.LIZ.LIZLLL("homepage_hot", arrayList, newItemList, i, i2, this.b);
                    List<Aweme> items3 = getItems();
                    Intrinsics.checkNotNull(items3);
                    items3.addAll(arrayList);
                    interfaceC999670c0o.onSuccess(arrayList);
                    replaceResult.LIZLLL = arrayList;
                    replaceResult.LIZ = 0;
                    replaceResult.LIZIZ = "success";
                    if (replaceResultLIZLLL != null && replaceResultLIZLLL.LIZ == 1) {
                        replaceResult.LIZ = replaceResultLIZLLL.LIZ;
                        replaceResult.LIZIZ = replaceResultLIZLLL.LIZIZ;
                    }
                    return replaceResult;
                }
                interfaceC999670c0o.LIZ(null, "invalid indexes");
                replaceResult.LIZ = 103;
                replaceResult.LIZIZ = "invalid indexes";
                return replaceResult;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.rec30", "repite", "java/lang/Exception", ProfileManager.VERSION);
                interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                replaceResult.LIZ = 104;
                replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
                replaceResult.LIZJ = e;
                return replaceResult;
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.rec30", "repite", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            replaceResult.LIZ = 104;
            replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
            replaceResult.LIZJ = e;
            return replaceResult;
        }
    }
}
