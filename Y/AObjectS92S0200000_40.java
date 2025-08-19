package Y;

import X.AbstractC21647719h2;
import X.AnonymousClass1018;
import X.AnonymousClass1019;
import X.C086L;
import X.C0UZY;
import X.C1027820ckD;
import X.C146D;
import X.C14DB;
import X.C14EY;
import X.C1654720t3L;
import X.C1670170tSG;
import X.C19E5;
import X.C19E6;
import X.C1AS2;
import X.C20124213ht;
import X.C20139813kP;
import X.C20174813q3;
import X.C20189313sO;
import X.C20212813wB;
import X.C20282814Hv;
import X.C20283014Hx;
import X.C399890FfM;
import X.C501040Je7;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668770tQ0;
import X.InterfaceC20188013sB;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusTagComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.Feed2025CNYFireWorksComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedNormalEggComponent;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.ad.AsyncAdInfo;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.button.FeedTabGuideBtnPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.ability.TabLandGuideTriggerEventConsumer;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$tabLandGuideQuickMudulePresenter$1;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$renderFirstFrame$1;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$resumePlay$1;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageStateComponent;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.tc.api.video.VideoParam;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.TimerTask;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class AObjectS92S0200000_40 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
        }
    }

    public static final void onChanged$3(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && CommonAdDataBaseUtils.LJJJ(((C146D) aObjectS92S0200000_40.l0).getAweme())) {
            ((Feed2025CNYFireWorksComponent) aObjectS92S0200000_40.l1).LJJLIIIJJIZ(true);
        }
    }

    public static final void onChanged$4(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) throws Resources.NotFoundException {
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && CommonAdDataBaseUtils.LJJJ(((C146D) aObjectS92S0200000_40.l0).getAweme())) {
            ((FeedNormalEggComponent) aObjectS92S0200000_40.l1).LJJLIIIJJIZ(true);
        }
    }

    public static final void onChanged$11(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        String str;
        EntranceParam entranceParam;
        if (!((Boolean) obj).booleanValue() && ((SmartRefreshLayout) aObjectS92S0200000_40.l0).getState() == RefreshState.Loading) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C20174813q3 c20174813q3 = (C20174813q3) aObjectS92S0200000_40.l1;
            long j = jElapsedRealtime - c20174813q3.e;
            ListenAwemeFragmentVM listenAwemeFragmentVM = c20174813q3.f;
            if (listenAwemeFragmentVM == null || (entranceParam = listenAwemeFragmentVM.a) == null || (str = entranceParam.s) == null) {
                str = "";
            }
            C20139813kP.LJIIL(j, "listen_video", str, "load_more", "list");
        }
        ((SmartRefreshLayout) aObjectS92S0200000_40.l0).LJIIL(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Integer] */
    public static final void onChanged$10(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        int iVU;
        String str = ((C20212813wB) obj).LIZIZ;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (iMFPageAbility != null) {
                iVU = iMFPageAbility.vU();
            } else {
                iVU = 1;
            }
            callResult.value = Integer.valueOf(iVU);
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || topTabAbility.currentTabPosition() != iIntValue) {
            ((MFPageStateComponent) aObjectS92S0200000_40.l0).handlePageStop(false);
        }
        if (!TextUtils.isEmpty(str)) {
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                topTabAbility2.setTabEnterMethod(4, iIntValue);
            }
            AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObjectS92S0200000_40.l1;
            Intrinsics.checkNotNull(str);
            abstractC21647719h2.Jl1(iIntValue, true, new TabRouteConfig("to_recommend_page", str, "MFPageStateComponent_observeToRecommendPage", 0));
            return;
        }
        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
        if (topTabAbility3 == null) {
            return;
        }
        topTabAbility3.setCurrentItem(iIntValue, true);
    }

    public static final void onChanged$12(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        EntranceParam entranceParam;
        String str;
        EntranceParam entranceParam2;
        String str2;
        if (!((Boolean) obj).booleanValue()) {
            String str3 = "";
            if (((SmartRefreshLayout) aObjectS92S0200000_40.l0).getState() == RefreshState.Refreshing) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C20174813q3 c20174813q3 = (C20174813q3) aObjectS92S0200000_40.l1;
                long j = jElapsedRealtime - c20174813q3.e;
                ListenAwemeFragmentVM listenAwemeFragmentVM = c20174813q3.f;
                if (listenAwemeFragmentVM != null && (entranceParam2 = listenAwemeFragmentVM.a) != null && (str2 = entranceParam2.s) != null) {
                    str3 = str2;
                }
                C20139813kP.LJIIL(j, "listen_video", str3, "refresh", "list");
            } else if (((SmartRefreshLayout) aObjectS92S0200000_40.l0).getState() == RefreshState.Loading) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                C20174813q3 c20174813q32 = (C20174813q3) aObjectS92S0200000_40.l1;
                long j2 = jElapsedRealtime2 - c20174813q32.e;
                ListenAwemeFragmentVM listenAwemeFragmentVM2 = c20174813q32.f;
                if (listenAwemeFragmentVM2 != null && (entranceParam = listenAwemeFragmentVM2.a) != null && (str = entranceParam.s) != null) {
                    str3 = str;
                }
                C20139813kP.LJIIL(j2, "listen_video", str3, "load_up", "list");
            }
        }
        ((SmartRefreshLayout) aObjectS92S0200000_40.l0).LJIILL(0, Boolean.FALSE, true);
    }

    public static final void onChanged$13(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        String str;
        EntranceParam entranceParam;
        if (!((Boolean) obj).booleanValue() && ((SmartRefreshLayout) aObjectS92S0200000_40.l0).getState() == RefreshState.Refreshing) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C20174813q3 c20174813q3 = (C20174813q3) aObjectS92S0200000_40.l1;
            long j = jElapsedRealtime - c20174813q3.e;
            ListenAwemeFragmentVM listenAwemeFragmentVM = c20174813q3.f;
            if (listenAwemeFragmentVM == null || (entranceParam = listenAwemeFragmentVM.a) == null || (str = entranceParam.s) == null) {
                str = "";
            }
            C20139813kP.LJIIL(j, "listen_video", str, "refresh", "list");
        }
        ((SmartRefreshLayout) aObjectS92S0200000_40.l0).LJIILL(0, Boolean.FALSE, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$14(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        if (feedPlayBaseParam != null) {
            if (C1670170tSG.LIZJ(((Fragment) aObjectS92S0200000_40.l1).getActivity(), feedPlayBaseParam.getId(), C1654720t3L.LIZ((Boolean) ((QPlayVM) ((Ref.ObjectRef) aObjectS92S0200000_40.l0).element).u.getValue()))) {
                C20124213ht.LIZIZ = 0L;
                C20124213ht.LIZJ = System.currentTimeMillis();
                C086L c086l = C086L.LIZ;
                Tc21VideoTimerUtils$renderFirstFrame$1 tc21VideoTimerUtils$renderFirstFrame$1 = new Tc21VideoTimerUtils$renderFirstFrame$1();
                c086l.getClass();
                C086L.LIZ(tc21VideoTimerUtils$renderFirstFrame$1);
                return;
            }
            C20124213ht.LIZJ = System.currentTimeMillis();
            C086L c086l2 = C086L.LIZ;
            Tc21VideoTimerUtils$resumePlay$1 tc21VideoTimerUtils$resumePlay$1 = (Tc21VideoTimerUtils$resumePlay$1) new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$resumePlay$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String str = C20124213ht.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resumePlay, lastStartPlayTime is ");
                    sb.append(C20124213ht.LIZJ);
                    CrashlyticsWrapper.log(3, str, StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            };
            c086l2.getClass();
            C086L.LIZ(tc21VideoTimerUtils$resumePlay$1);
        }
    }

    public static final void onChanged$2(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        String aid;
        View view;
        Integer num = (Integer) obj;
        C14DB c14db = ((AdBonusTagComponent) aObjectS92S0200000_40.l0).B;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        AdQpons adQpons = c14db.LJI;
        int iCoerceAtLeast = 0;
        if (adQpons != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(adQpons.LJFF(), 0);
        }
        long j = iIntValue;
        if (iCoerceAtLeast >= j && (view = c14db.LIZJ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, c14db.LJIIIIZZ);
        }
        final Pair pair = new Pair(Long.valueOf(RangesKt___RangesKt.coerceAtLeast((j - 500) - LivePhotoEditExperiments.DEFAULT, 0L)), c14db.LJIIIZ);
        AdFeedPlayerVM adFeedPlayerVM = ((AdBonusTagComponent) aObjectS92S0200000_40.l0).d;
        if (adFeedPlayerVM != null) {
            Aweme aweme = ((C146D) aObjectS92S0200000_40.l1).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            adFeedPlayerVM.Yk1(new C501040Je7(aid, ((Number) pair.getFirst()).longValue(), 0, new Function2<String, Long, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusTagComponent$onLynxButtonFallbackEvent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Long l) {
                    l.longValue();
                    pair.getSecond().run();
                    return Unit.INSTANCE;
                }
            }, null, 20), true);
        }
    }

    public static final void onChanged$6(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        final CacheLoaderV2 cacheLoaderV2 = (CacheLoaderV2) aObjectS92S0200000_40.l0;
        if (!cacheLoaderV2.LJII) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.02g9
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    cacheLoaderV2.LJJIJIIJI(false);
                    it.onNext(Unit.INSTANCE);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40((CacheLoaderV2) aObjectS92S0200000_40.l0, (C0UZY) aObjectS92S0200000_40.l1, 10), 20));
        } else {
            cacheLoaderV2.LJJIIZI((C0UZY) aObjectS92S0200000_40.l1);
        }
    }

    public static final void onChanged$0(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        int iIntValue;
        Float f = (Float) obj;
        C20282814Hv c20282814Hv = (C20282814Hv) aObjectS92S0200000_40.l0;
        AppCompatTextView appCompatTextView = (AppCompatTextView) aObjectS92S0200000_40.l1;
        Intrinsics.checkNotNull(appCompatTextView);
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        if (c20282814Hv.getContext() != null) {
            String string = null;
            C20189313sO c20189313sO = null;
            if (c20282814Hv.l.LIZ != 1) {
                AObjectS92S0200000_40 aObjectS92S0200000_402 = c20282814Hv.j;
                if (aObjectS92S0200000_402 != null) {
                    C20189313sO c20189313sO2 = c20282814Hv.e;
                    if (c20189313sO2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    } else {
                        c20189313sO = c20189313sO2;
                    }
                    c20189313sO.a.removeObserver(aObjectS92S0200000_402);
                    return;
                }
                return;
            }
            VideoParam videoParam = c20282814Hv.d;
            if (videoParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParams");
                videoParam = null;
            }
            Integer numLIZIZ = videoParam.LIZIZ();
            if (numLIZIZ == null) {
                return;
            }
            numLIZIZ.intValue();
            C20189313sO c20189313sO3 = c20282814Hv.e;
            if (c20189313sO3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                c20189313sO3 = null;
            }
            if (!(!Intrinsics.areEqual(c20189313sO3.c.getValue(), Boolean.TRUE)) || (iIntValue = numLIZIZ.intValue() - ((int) fFloatValue)) <= 0) {
                return;
            }
            Context context = c20282814Hv.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f1187e6, Integer.valueOf(iIntValue));
            }
            appCompatTextView.setText(string);
        }
    }

    public static final void onChanged$5(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        Long first;
        String string;
        Long lValueOf;
        SimilarAdInfo similarAdInfo;
        AsyncAdInfo asyncAdInfo;
        SimilarAdModel second;
        Pair<Long, SimilarAdModel> pair = (Pair) obj;
        StringBuilder sb = StringBuilderCache.get();
        String str = SimilarAdFeedComponent.v1;
        sb.append(str);
        sb.append(" setSimilarAdModelInfo: ts: ");
        SimilarAdModel similarAdModel = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append(";similarAdModel: ");
        if (pair == null || (second = pair.getSecond()) == null || (string = second.toString()) == null) {
            string = "empty";
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        ((SimilarAdFeedComponent) aObjectS92S0200000_40.l0).G = pair;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" gap0Aweme ts: ");
        Aweme aweme = ((C146D) aObjectS92S0200000_40.l1).getAweme();
        if (aweme != null && (asyncAdInfo = aweme.getAsyncAdInfo()) != null) {
            lValueOf = Long.valueOf(asyncAdInfo.getAsyncGetAdTs());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append("; similarAdModel: ");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((C146D) aObjectS92S0200000_40.l1).getAweme());
        if (awemeRawAdLIZIZ != null && (similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo()) != null) {
            similarAdModel = similarAdInfo.getSimilarAdModel();
        }
        sb2.append(similarAdModel);
        StringBuilderCache.release(sb2);
    }

    public static final void onChanged$7(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        long jLJ;
        Integer num = (Integer) obj;
        if (((OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0).LJIIJJI == 0) {
            ((InterfaceC20188013sB) aObjectS92S0200000_40.l1).LIZ(100);
            OfflineReportEvent.LJJIL = 100;
        } else {
            ((InterfaceC20188013sB) aObjectS92S0200000_40.l1).LIZ((num.intValue() * 100) / ((OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0).LJIIJJI);
            OfflineReportEvent.LJJIL = (num.intValue() * 100) / ((OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0).LJIIJJI;
            if (1 == (num.intValue() * 100) / ((OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0).LJIIJJI) {
                OfflineReportEvent.LJJIJLIJ = SystemClock.uptimeMillis() - OfflineReportEvent.LJJIJL;
            }
        }
        if (((OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0).LJIIIIZZ == 0 && OfflineKevaUtils.LJ() > 0) {
            jLJ = OfflineKevaUtils.LJ();
        } else {
            jLJ = ((OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0).LJIIIIZZ;
        }
        OfflineKevaUtils.LJIIZILJ(jLJ);
        final OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aObjectS92S0200000_40.l0;
        if (cacheLoader.LJII) {
            int i = OfflineReportEvent.LJJIL;
            if (cacheLoader.LJJI) {
                OfflineReportEvent.LJI(7);
                cacheLoader.LJJI = false;
            }
            if (i < 100) {
                Iterator<TimerTask> it = cacheLoader.LJJ.iterator();
                while (it.hasNext()) {
                    it.next().cancel();
                }
                TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.13sA
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            OfflineModeCacheVideoManager.CacheLoader cacheLoader2 = cacheLoader;
                            if (!cacheLoader2.LJIJJ && !cacheLoader2.LJJIFFI) {
                                OfflineReportEvent.LJFF(7);
                                cacheLoader.LJJI = true;
                            }
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                };
                cacheLoader.LJJ.add(transmitTimerTask);
                cacheLoader.LJIL.schedule(transmitTimerTask, 60000L);
                return;
            }
            if (i == 100) {
                Iterator<TimerTask> it2 = cacheLoader.LJJ.iterator();
                while (it2.hasNext()) {
                    it2.next().cancel();
                }
                OfflineReportEvent.LJFF(0);
                cacheLoader.LJJI = false;
            }
        }
    }

    public static final void onChanged$8(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        Integer num;
        String str;
        Pair pair = (Pair) obj;
        Aweme awemeLJJIJLIJ = ((FeedTabGuideBtnPresenter) aObjectS92S0200000_40.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (num = ((FeedTabGuideBtnPresenter) aObjectS92S0200000_40.l0).F) != null) {
            int iIntValue = num.intValue();
            if (pair != null && Intrinsics.areEqual(pair.getSecond(), awemeLJJIJLIJ.getAid()) && !((FeedTabGuideBtnPresenter) aObjectS92S0200000_40.l0).q.isShowing() && ((Number) pair.getFirst()).floatValue() >= iIntValue) {
                String aid = awemeLJJIJLIJ.getAid();
                String str2 = "";
                if (aid == null) {
                    aid = "";
                }
                String str3 = ((FeedTabGuideBtnPresenter) aObjectS92S0200000_40.l0).h;
                if (str3 == null) {
                    str3 = "";
                }
                C14EY c14ey = (C14EY) aObjectS92S0200000_40.l1;
                if (c14ey != null && (str = c14ey.LIZIZ) != null) {
                    str2 = str;
                }
                C1AS2 c1as2 = C1AS2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeVM videoProgressChangeWithAid aid ");
                sb.append(aid);
                sb.append(", enterFrom ");
                sb.append(str3);
                sb.append(", targetTabId ");
                sb.append(str2);
                sb.append(", playPct ");
                sb.append(iIntValue);
                sb.append(", progress ");
                sb.append(((Number) pair.getFirst()).floatValue());
                c1as2.LIZLLL("TabLandGuidePresenter", StringBuilderCache.release(sb));
                ((FeedTabGuideBtnPresenter) aObjectS92S0200000_40.l0).F = null;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("aweme_id", aid);
                eventMapBuilder.appendParam("enter_from", str3);
                eventMapBuilder.appendParam("btn_tab_id", str2);
                eventMapBuilder.appendParam("threshold", iIntValue);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("tab_guide_btn_reach_video_play_progress", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.mob.FeedTabGuideMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.mob.FeedTabGuideMobHelper", "mobButtonReachVideoPlayProgress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.14Hz] */
    public static final void onChanged$1(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        C399890FfM c399890FfM;
        Integer numLIZIZ;
        String string;
        final C20282814Hv c20282814Hv = (C20282814Hv) aObjectS92S0200000_40.l0;
        final AppCompatTextView view = (AppCompatTextView) aObjectS92S0200000_40.l1;
        Intrinsics.checkNotNull(view);
        c20282814Hv.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (c20282814Hv.l.LIZ != 3) {
            Context context = c20282814Hv.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f1187e6, 0);
            } else {
                string = null;
            }
            view.setText(string);
        }
        if (c20282814Hv.l.LIZ < 2) {
            Context context2 = c20282814Hv.getContext();
            if (context2 != null && !NetworkUtils.isNetworkAvailable(context2)) {
                DmtToast.makeNeutralToast(context2, context2.getString(R.string.__res_0x7f1137b4)).show();
                return;
            }
            c20282814Hv.l.LIZ();
            View view2 = c20282814Hv.getView();
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.14I0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c20282814Hv.getContext() == null) {
                            return;
                        }
                        C20282814Hv c20282814Hv2 = c20282814Hv;
                        if (c20282814Hv2.l.LIZ == 2) {
                            view.setText(c20282814Hv2.getString(R.string.__res_0x7f1187ec));
                        }
                    }
                }, 1000L);
            }
            Context context3 = c20282814Hv.getContext();
            if (context3 == null) {
                context3 = AppContextManager.INSTANCE.getApplicationContext();
            }
            VideoParam param = c20282814Hv.d;
            if (param == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParams");
                param = null;
            }
            ?? r3 = new C19E5() { // from class: X.14Hz
                @Override // X.C19E5
                public final void LIZ(final String str, final boolean z) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SimpleVideoFragment$onVideoComplete$3_onCallback");
                    final C20282814Hv c20282814Hv2 = c20282814Hv;
                    final AppCompatTextView appCompatTextView = view;
                    transmitHandler.post(new Runnable() { // from class: X.14Hw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String string2;
                            ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL;
                            if (z && !TextUtils.isEmpty(str)) {
                                string2 = str;
                            } else if (z && TextUtils.isEmpty(str)) {
                                string2 = c20282814Hv2.getString(R.string.__res_0x7f1137b3);
                            } else {
                                string2 = c20282814Hv2.getString(R.string.__res_0x7f1137b4);
                            }
                            if (z && c20282814Hv2.isAdded()) {
                                C831460Wcn c831460Wcn = c20282814Hv2.h;
                                if (c831460Wcn != null) {
                                    c831460Wcn.LIZJ();
                                }
                                c20282814Hv2.l.LIZ();
                                appCompatTextView.setText(c20282814Hv2.getString(R.string.__res_0x7f1187e8));
                                VideoParam videoParam = c20282814Hv2.d;
                                if (videoParam == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mParams");
                                    videoParam = null;
                                }
                                if (videoParam != null && videoParam.LIZ() != null && (iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL()) != null) {
                                    iCommerceNationalTaskServiceLJJIIJZLJL.LIZIZ("task_finish", C20283114Hy.LIZ(videoParam));
                                }
                            }
                            Context context4 = c20282814Hv2.getContext();
                            if (context4 == null) {
                                context4 = AppContextManager.INSTANCE.getApplicationContext();
                            }
                            DmtToast.makeNeutralToast(context4, string2).show();
                        }
                    });
                }
            };
            Intrinsics.checkNotNullParameter(context3, "context");
            Intrinsics.checkNotNullParameter(param, "param");
            C20283014Hx c20283014HxLIZ = param.LIZ();
            if (c20283014HxLIZ == null) {
                return;
            }
            List<C399890FfM> listLJ = c20283014HxLIZ.LJ();
            if (!Intrinsics.areEqual("light_mission_detail", c20283014HxLIZ.LIZIZ())) {
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(context3)) {
                DmtToast.makeNeutralToast(context3, context3.getString(R.string.__res_0x7f1137b4)).show();
                return;
            }
            if (listLJ == null || listLJ.size() <= 0 || listLJ == null || (c399890FfM = listLJ.get(0)) == null || (numLIZIZ = c399890FfM.LIZIZ()) == null || numLIZIZ.intValue() != 550) {
                return;
            }
            String strLIZLLL = c20283014HxLIZ.LIZLLL();
            String strLIZ = c399890FfM.LIZ();
            Integer numLIZJ = c399890FfM.LIZJ();
            String strLIZ2 = c20283014HxLIZ.LIZ();
            String strLIZJ = c20283014HxLIZ.LIZJ();
            String strLJIIL = param.LJIIL();
            ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
            if (iCommerceNationalTaskServiceLJJIIJZLJL == 0) {
                return;
            }
            String str = "";
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            if (strLIZ == null) {
                strLIZ = "";
            }
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            iCommerceNationalTaskServiceLJJIIJZLJL.LJFF(new C19E6(3, strLIZLLL, strLIZ, strLIZ2, str, strLJIIL, numLIZJ), r3);
        }
    }

    public static final void onChanged$9(AObjectS92S0200000_40 aObjectS92S0200000_40, Object obj) {
        String aid;
        String aid2;
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Aweme aweme2;
        String aid3;
        String string;
        String aid4;
        Aweme aweme3;
        InterfaceC1668770tQ0 interfaceC1668770tQ0;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext2;
        Aweme aweme4;
        Boolean bool = (Boolean) obj;
        if (((TabLandGuideModule) aObjectS92S0200000_40.l0).y != null) {
            String str = "";
            if (bool.booleanValue()) {
                TabLandGuideModule tabLandGuideModule = (TabLandGuideModule) aObjectS92S0200000_40.l0;
                tabLandGuideModule.A = 0.0f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("curviewHolder is select now,aid = ");
                VideoItemParams videoItemParams = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
                if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
                    aid3 = aweme4.getAid();
                } else {
                    aid3 = null;
                }
                sb.append(aid3);
                sb.append(",the tablandinfo = ");
                C1027820ckD c1027820ckD = ((TabLandGuideModule) aObjectS92S0200000_40.l0).r;
                if (c1027820ckD != null) {
                    string = c1027820ckD.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                tabLandGuideModule.LJJII(StringBuilderCache.release(sb));
                TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer = ((TabLandGuideModule) aObjectS92S0200000_40.l0).x;
                if (tabLandGuideTriggerEventConsumer != null) {
                    EventBusWrapper.unregister(tabLandGuideTriggerEventConsumer);
                }
                TabLandGuideModule tabLandGuideModule2 = (TabLandGuideModule) aObjectS92S0200000_40.l0;
                tabLandGuideModule2.x = null;
                WeakReference weakReference = new WeakReference((TabLandGuideModule) aObjectS92S0200000_40.l0);
                VideoItemParams videoItemParams2 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
                Intrinsics.checkNotNull(videoItemParams2);
                tabLandGuideModule2.x = new TabLandGuideTriggerEventConsumer(weakReference, new WeakReference(videoItemParams2.fragment));
                VideoItemParams videoItemParams3 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
                if (videoItemParams3 != null && (interfaceC1659530tB62 = videoItemParams3.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                    feedPlayerContext2.observerForever(((TabLandGuideModule) aObjectS92S0200000_40.l0).E);
                } else {
                    ((TabLandGuideModule) aObjectS92S0200000_40.l0).LJJII("player context is null, can't listen player progress success");
                }
                TabLandGuideModule$tabLandGuideQuickMudulePresenter$1 tabLandGuideModule$tabLandGuideQuickMudulePresenter$1 = (TabLandGuideModule$tabLandGuideQuickMudulePresenter$1) aObjectS92S0200000_40.l1;
                IHomePageTabsChangeService iHomePageTabsChangeService = tabLandGuideModule$tabLandGuideQuickMudulePresenter$1.a;
                if (iHomePageTabsChangeService != null) {
                    iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
                }
                tabLandGuideModule$tabLandGuideQuickMudulePresenter$1.a = null;
                ((TabLandGuideModule$tabLandGuideQuickMudulePresenter$1) aObjectS92S0200000_40.l1).a = HomePageTabsOnSelectDelegte.LIZ();
                IHomePageTabsChangeService iHomePageTabsChangeService2 = ((TabLandGuideModule$tabLandGuideQuickMudulePresenter$1) aObjectS92S0200000_40.l1).a;
                if (iHomePageTabsChangeService2 != null) {
                    iHomePageTabsChangeService2.registerHomePageTabsChangeListener(new ALambdaS924S0100000_40((TabLandGuideModule) aObjectS92S0200000_40.l0, 101));
                }
                TabLandGuideModule tabLandGuideModule3 = (TabLandGuideModule) aObjectS92S0200000_40.l0;
                VideoItemParams videoItemParams4 = tabLandGuideModule3.y;
                if (videoItemParams4 != null && (interfaceC1668770tQ0 = videoItemParams4.mECVideoViewHolder) != null) {
                    interfaceC1668770tQ0.LIZLLL(new ALambdaS924S0100000_40(tabLandGuideModule3, 102));
                }
                VideoItemParams videoItemParams5 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
                if (videoItemParams5 == null || (aweme3 = videoItemParams5.getAweme()) == null || (aid4 = aweme3.getAid()) == null) {
                    aid4 = "";
                }
                String str2 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).q;
                if (str2 != null) {
                    str = str2;
                }
                EventBusWrapper.post(new AnonymousClass1019(aid4, str));
                return;
            }
            TabLandGuideModule tabLandGuideModule4 = (TabLandGuideModule) aObjectS92S0200000_40.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("curviewHolder is unselect now,aid = ");
            VideoItemParams videoItemParams6 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
            if (videoItemParams6 != null && (aweme2 = videoItemParams6.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            tabLandGuideModule4.LJJII(StringBuilderCache.release(sb2));
            TabLandGuideModule tabLandGuideModule5 = (TabLandGuideModule) aObjectS92S0200000_40.l0;
            BuildersKt__Builders_commonKt.async$default(tabLandGuideModule5.C, null, null, new TabLandGuideModule$tabLandGuideQuickMudulePresenter$1$pageSelectedObserver$1$4(tabLandGuideModule5, null), 3, null);
            TabLandGuideTriggerEventConsumer tabLandGuideTriggerEventConsumer2 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).x;
            if (tabLandGuideTriggerEventConsumer2 != null) {
                EventBusWrapper.unregister(tabLandGuideTriggerEventConsumer2);
            }
            VideoItemParams videoItemParams7 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
            if (videoItemParams7 != null && (interfaceC1659530tB6 = videoItemParams7.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.removeObserverForever(((TabLandGuideModule) aObjectS92S0200000_40.l0).E);
            }
            VideoItemParams videoItemParams8 = ((TabLandGuideModule) aObjectS92S0200000_40.l0).y;
            if (videoItemParams8 == null || (aweme = videoItemParams8.getAweme()) == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            TabLandGuideModule tabLandGuideModule6 = (TabLandGuideModule) aObjectS92S0200000_40.l0;
            String str3 = tabLandGuideModule6.q;
            if (str3 != null) {
                str = str3;
            }
            EventBusWrapper.post(new AnonymousClass1018(aid2, str, Float.valueOf(tabLandGuideModule6.A)));
            TabLandGuideModule$tabLandGuideQuickMudulePresenter$1 tabLandGuideModule$tabLandGuideQuickMudulePresenter$12 = (TabLandGuideModule$tabLandGuideQuickMudulePresenter$1) aObjectS92S0200000_40.l1;
            IHomePageTabsChangeService iHomePageTabsChangeService3 = tabLandGuideModule$tabLandGuideQuickMudulePresenter$12.a;
            if (iHomePageTabsChangeService3 != null) {
                iHomePageTabsChangeService3.removeAllHomePageTabsChangeListener();
            }
            tabLandGuideModule$tabLandGuideQuickMudulePresenter$12.a = null;
        }
    }

    public AObjectS92S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
