package Y;

import X.C1167380gNJ;
import X.C1169060gQ1;
import X.C1169070gQ2;
import X.C1178790gfi;
import X.C1179040gg7;
import X.C1179050gg8;
import X.C1180010ghg;
import X.C1180110ghq;
import X.C1189510gx0;
import X.C1189540gx3;
import X.C1200840hFH;
import X.C1200870hFK;
import X.C1205550hMs;
import X.C1205590hMw;
import X.C1221030hlq;
import X.C1231630i2w;
import X.C1290820jaP;
import X.C1IUN;
import X.C365601Nj;
import X.C877770YOu;
import X.InterfaceC1189660gxF;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseAllFragment;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadWebXExperiment;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.SearchEpisodeDataList;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordTimeCost;
import com.ss.android.ugc.aweme.discover.tabguide.ImageGuide;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.search.IByteSyncInitService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.bytesync.BytesyncStreamDataManager;
import com.ss.android.ugc.aweme.search.common.repo.IMallSearchAPi;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchLynxSchemaDecodeExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchTransferBitmapEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.ByteSyncInitServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ACallableS413S0100000_26 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$16(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        return ((Function0) aCallableS413S0100000_26.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        return Boolean.valueOf(((C1221030hlq) aCallableS413S0100000_26.l0).LIZ());
    }

    public static final Object call$10(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        C1169070gQ2.LIZ((Type) aCallableS413S0100000_26.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        C1169060gQ1.LIZ((Type) aCallableS413S0100000_26.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        ((Runnable) aCallableS413S0100000_26.l0).run();
        return null;
    }

    public static final Object call$9(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        ((FeedBottomBasePresenter) aCallableS413S0100000_26.l0).LJJJLL();
        ((FeedBottomBasePresenter) aCallableS413S0100000_26.l0).LJJLIIIJ();
        return null;
    }

    public static final Object call$11(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        for (Type type : (Type[]) aCallableS413S0100000_26.l0) {
            C1169070gQ2.LIZ(type);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        C1179040gg7.LIZ((Uri) aCallableS413S0100000_26.l0, "saas_mall_search");
        C1179040gg7.LIZIZ((Uri) aCallableS413S0100000_26.l0, "saas_mall_search");
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        TransmitHandler transmitHandler = BytesyncStreamDataManager.LIZ;
        IByteSyncInitService iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin = ByteSyncInitServiceImpl.createIByteSyncInitServicebyMonsterPlugin(false);
        if (iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin != null) {
            iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin.initByteSyncSdk();
        }
        ((Function0) aCallableS413S0100000_26.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        for (Type type : (Type[]) aCallableS413S0100000_26.l0) {
            C1169060gQ1.LIZ(type);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        IWebPreCreateService iWebPreCreateService;
        if (((Boolean) SearchPreloadWebXExperiment.LIZ.getValue()).booleanValue() && (iWebPreCreateService = (IWebPreCreateService) StandardServiceManager.INSTANCE.get(IWebPreCreateService.class)) != null) {
            iWebPreCreateService.submitPreCreateWebView((Context) aCallableS413S0100000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS413S0100000_26 aCallableS413S0100000_26) throws Throwable {
        Observable<C365601Nj> observableSearchFeelGoodEntranceReport;
        IMallSearchAPi iMallSearchAPi = SearchRepo.LIZLLL;
        if (iMallSearchAPi != null) {
            observableSearchFeelGoodEntranceReport = iMallSearchAPi.searchFeelGoodEntranceReport((Map) aCallableS413S0100000_26.l0);
        } else {
            observableSearchFeelGoodEntranceReport = null;
        }
        Single.fromObservable(observableSearchFeelGoodEntranceReport).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<C365601Nj>() { // from class: X.0gY9
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C365601Nj reportResponse) {
                Intrinsics.checkNotNullParameter(reportResponse, "reportResponse");
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS413S0100000_26 aCallableS413S0100000_26) throws ExecutionException, InterruptedException {
        String str = SearchApi.LIZ;
        C1200840hFH requestParams = (C1200840hFH) aCallableS413S0100000_26.l0;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        try {
            SearchEpisodeDataList searchEpisodeDataList = SearchApi.LIZIZ().searchVSEpisodeList(requestParams.LIZ, requestParams.LJIIIIZZ, (int) requestParams.LIZIZ, requestParams.LIZJ).get();
            Intrinsics.checkNotNullExpressionValue(searchEpisodeDataList, "get(...)");
            return searchEpisodeDataList;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchVsEpisodeList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$23(ACallableS413S0100000_26 aCallableS413S0100000_26) throws ExecutionException, InterruptedException {
        String str = SearchApi.LIZ;
        C1200840hFH requestParams = (C1200840hFH) aCallableS413S0100000_26.l0;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        try {
            SearchEpisodeDataList searchEpisodeDataList = SearchApi.LIZIZ().searchMovieEpisodeList(requestParams.LIZ, requestParams.LIZIZ, requestParams.LIZJ, requestParams.LIZLLL, requestParams.LJ, requestParams.LJFF, requestParams.LJI, requestParams.LJII).get();
            Intrinsics.checkNotNullExpressionValue(searchEpisodeDataList, "get(...)");
            return searchEpisodeDataList;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchMovieEpisodeList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$6(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        ImageGuide imageGuide = (ImageGuide) aCallableS413S0100000_26.l0;
        imageGuide.LIZ(imageGuide.LIZIZ.LJI(), new ALambdaS910S0100000_26((ImageGuide) aCallableS413S0100000_26.l0, 68));
        ImageGuide imageGuide2 = (ImageGuide) aCallableS413S0100000_26.l0;
        imageGuide2.LIZ(imageGuide2.LIZIZ.LIZIZ(), null);
        ImageGuide imageGuide3 = (ImageGuide) aCallableS413S0100000_26.l0;
        imageGuide3.LIZ(imageGuide3.LIZIZ.LIZJ(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        Collection<AiCardRenderInfo> collectionValues = ((C1205590hMw) aCallableS413S0100000_26.l0).LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((AiCardRenderInfo) obj).getHasReported()) {
                arrayList.add(obj);
            }
        }
        C1205590hMw c1205590hMw = (C1205590hMw) aCallableS413S0100000_26.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AiCardRenderInfo aiCardRenderInfo = (AiCardRenderInfo) it.next();
            if (!C1205550hMs.LIZJ(aiCardRenderInfo.getTs_card_render_done())) {
                aiCardRenderInfo.setTs_card_render_done(aiCardRenderInfo.getTsCardRenderDoneLocal());
            }
            Intrinsics.checkNotNull(aiCardRenderInfo);
            C1205550hMs.LJFF(c1205590hMw, aiCardRenderInfo);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        if (((PoiSearchBar) aCallableS413S0100000_26.l0).e == null) {
            PoiSearchBar poiSearchBar = (PoiSearchBar) aCallableS413S0100000_26.l0;
            synchronized (poiSearchBar.f) {
                if (poiSearchBar.e == null) {
                    LifecycleOwner lifecycleOwner = poiSearchBar.getConfig().LJFF;
                    poiSearchBar.e = C1IUN.LIZJ.t();
                    SearchEnterParam searchEnterParamLIZ = C1179050gg8.LIZ(poiSearchBar.getActivity(), poiSearchBar.getConfig().LIZLLL, poiSearchBar.getConfig().LIZ, poiSearchBar.getEnterFromSecond(), poiSearchBar.getVideoPhWord(), poiSearchBar.getLabelType());
                    InterfaceC1189660gxF interfaceC1189660gxF = poiSearchBar.e;
                    if (interfaceC1189660gxF != null) {
                        ((C1189510gx0) interfaceC1189660gxF).LIZIZ(lifecycleOwner, searchEnterParamLIZ);
                    }
                    if (poiSearchBar.e != null) {
                        C1189540gx3 listener = poiSearchBar.A;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        ((ArrayList) C1189510gx0.LJIILJJIL).add(listener);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        Intent intent;
        JSONObject jSONObjectLJJJJJ;
        ChooseAllFragment chooseAllFragment = (ChooseAllFragment) aCallableS413S0100000_26.l0;
        chooseAllFragment.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        FragmentActivity activity = chooseAllFragment.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && iPoiServiceLLJJJJLIIL != null && (jSONObjectLJJJJJ = iPoiServiceLLJJJJLIIL.LJJJJJ(intent)) != null) {
            BcmParams bcmParams = new BcmParams();
            try {
                bcmParams.put("life_alliance_task_id", jSONObjectLJJJJJ.optString("life_task_id"));
                bcmParams.put("life_alliance_task_order_id", jSONObjectLJJJJJ.optString("life_task_order_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.fra.cho13", "alifbcp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via((Fragment) chooseAllFragment);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        VisualSearchTransferBitmapEvent visualSearchTransferBitmapEvent = new VisualSearchTransferBitmapEvent();
        visualSearchTransferBitmapEvent.LJLJL(1);
        visualSearchTransferBitmapEvent.LJLJLJ(2);
        VisualSearchParams visualSearchParams = ((VisualSearchActivity) aCallableS413S0100000_26.l0).c;
        String str = "";
        if (visualSearchParams == null || (enterFrom = visualSearchParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        visualSearchTransferBitmapEvent.LJJIJIIJI(enterFrom);
        VisualSearchParams visualSearchParams2 = ((VisualSearchActivity) aCallableS413S0100000_26.l0).c;
        if (visualSearchParams2 == null || (enterFromSecond = visualSearchParams2.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        visualSearchTransferBitmapEvent.LJJJLL(enterFromSecond);
        VisualSearchParams visualSearchParams3 = ((VisualSearchActivity) aCallableS413S0100000_26.l0).c;
        if (visualSearchParams3 != null && (searchFrom = visualSearchParams3.getSearchFrom()) != null) {
            str = searchFrom;
        }
        visualSearchTransferBitmapEvent.LJJJLZIJ(str);
        visualSearchTransferBitmapEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", ((C1231630i2w) aCallableS413S0100000_26.l0).LIZJ), TuplesKt.to("search_entrance_style", "icon"), TuplesKt.to("process_id", ((C1231630i2w) aCallableS413S0100000_26.l0).LJI.getProcessId())), "com.ss.android.ugc.aweme.interest.mob.InterestMobHelper", "com.ss.android.ugc.aweme.interest.mob.InterestMobHelper$mobPullSearch$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS413S0100000_26 aCallableS413S0100000_26) throws ExecutionException, InterruptedException {
        String str = SearchApi.LIZ;
        C1200870hFK param = (C1200870hFK) aCallableS413S0100000_26.l0;
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            SearchApi.RealApi realApiLIZ = SearchApi.LIZ();
            String str2 = param.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            SearchCommodityAggregateResponse searchCommodityAggregateResponse = realApiLIZ.searchUrlEcomListFuture(str2, param.LIZIZ, param.LIZJ, param.LIZLLL, param.LJ, param.LJFF, param.LJI, param.LJII, param.LJIIIIZZ, param.LJIIIZ).get();
            Intrinsics.checkNotNullExpressionValue(searchCommodityAggregateResponse, "get(...)");
            return searchCommodityAggregateResponse;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchUrlEcomAwemeList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$7(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        for (Class cls : (Class[]) aCallableS413S0100000_26.l0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ConstructorConstructor constructorConstructor = C1290820jaP.LIZ;
            TypeToken typeToken = TypeToken.get(cls);
            Intrinsics.checkNotNullExpressionValue(typeToken, "get(...)");
            C1290820jaP.LIZ(typeToken, cls);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ClassLoadBooster.loadClass: ");
            sb.append(cls.getSimpleName());
            sb.append(", cost: ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            CachalotALog.LJ("GeneralCachalotFeedViewModule", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        Bundle extras;
        Bundle extras2;
        if (((Number) PhotoSearchLynxSchemaDecodeExperiment.LIZ.getValue()).intValue() == 1) {
            ICommodityBusinessService.LIZ.getClass();
            ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
            if (iCommodityBusinessServiceLIZ != null) {
                iCommodityBusinessServiceLIZ.LJJJ();
            }
        }
        RouteIntent routeIntent = (RouteIntent) aCallableS413S0100000_26.l0;
        Uri uriBuild = null;
        setKeySet = null;
        Set<String> setKeySet = null;
        uriBuild = null;
        if (routeIntent != null && routeIntent.getUri() != null) {
            Uri uri = routeIntent.getUri();
            Intent extra = routeIntent.getExtra();
            if (extra != null) {
                extras = extra.getExtras();
            } else {
                extras = null;
            }
            Intent extra2 = routeIntent.getExtra();
            if (extra2 != null && (extras2 = extra2.getExtras()) != null) {
                setKeySet = extras2.keySet();
            }
            if (extras != null && setKeySet != null) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                for (String str : setKeySet) {
                    Object obj = extras.get(str);
                    if (obj == null) {
                        obj = "";
                    }
                    builderBuildUpon.appendQueryParameter(str, String.valueOf(obj));
                }
                uriBuild = builderBuildUpon.build();
            } else {
                uriBuild = uri;
            }
        }
        C1179040gg7.LIZ(uriBuild, "photo_search");
        C1179040gg7.LIZIZ(uriBuild, "photo_search");
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS413S0100000_26 aCallableS413S0100000_26) throws JSONException, NumberFormatException {
        long j;
        SuggestWordExtraInfo suggestWordExtraInfoLIZIZ;
        SuggestWordTimeCost suggestWordTimeCostLIZ;
        String strLIZ;
        SuggestWordExtraInfo suggestWordExtraInfoLIZIZ2;
        SuggestWordTimeCost suggestWordTimeCostLIZ2;
        String strLIZIZ;
        C1167380gNJ c1167380gNJ = (C1167380gNJ) aCallableS413S0100000_26.l0;
        if (c1167380gNJ != null) {
            try {
                long j2 = c1167380gNJ.LJFF;
                long j3 = c1167380gNJ.LIZIZ;
                long j4 = j2 - j3;
                long j5 = c1167380gNJ.LIZJ;
                long j6 = j5 - j3;
                long j7 = c1167380gNJ.LIZLLL - j5;
                SuggestWordResponse suggestWordResponse = c1167380gNJ.LJ;
                long j8 = 0;
                if (suggestWordResponse != null && (suggestWordExtraInfoLIZIZ2 = suggestWordResponse.LIZIZ()) != null && (suggestWordTimeCostLIZ2 = suggestWordExtraInfoLIZIZ2.LIZ()) != null && (strLIZIZ = suggestWordTimeCostLIZ2.LIZIZ()) != null) {
                    j = Long.parseLong(strLIZIZ);
                } else {
                    j = 0;
                }
                SuggestWordResponse suggestWordResponse2 = c1167380gNJ.LJ;
                if (suggestWordResponse2 != null && (suggestWordExtraInfoLIZIZ = suggestWordResponse2.LIZIZ()) != null && (suggestWordTimeCostLIZ = suggestWordExtraInfoLIZIZ.LIZ()) != null && (strLIZ = suggestWordTimeCostLIZ.LIZ()) != null) {
                    j8 = Long.parseLong(strLIZ);
                }
                long j9 = c1167380gNJ.LJFF - c1167380gNJ.LIZLLL;
                String str = c1167380gNJ.LJI;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", c1167380gNJ.LIZ);
                jSONObject.put("placeholder_draw_time", j4);
                jSONObject.put("placeholder_before_req_time", j6);
                jSONObject.put("placeholder_req_to_res_time", j7);
                jSONObject.put("placeholder_server_inner_time", j);
                jSONObject.put("placeholder_server_engine_time", j8);
                jSONObject.put("placeholder_network_time", j7 - j);
                jSONObject.put("placeholder_render_time", j9);
                jSONObject.put("search_style", str);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_transfer_native", jSONObject, "com.ss.android.ugc.aweme.discover.metrics.SearchIntermediatePageShowEventTracker", "com.ss.android.ugc.aweme.discover.metrics.SearchIntermediatePageShowEventTracker$mobHintEvent$1", "call", "()V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.SearchIntermediatePageShowEventTracker$mobHintEvent$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        String str;
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LLIIL("guide_search");
        String str2 = "search_order_center";
        if (C1178790gfi.LIZ(((C1180010ghg) aCallableS413S0100000_26.l0).getContext())) {
            str = "search_order_center";
        } else {
            str = "ecommerce";
        }
        trendingShowMobEvent.LJZI(str);
        if (!C1178790gfi.LIZ(((C1180010ghg) aCallableS413S0100000_26.l0).getContext())) {
            str2 = "search_ecommerce";
        }
        trendingShowMobEvent.LJJIJIIJI(str2);
        trendingShowMobEvent.LJJLIIIJ(((C1180010ghg) aCallableS413S0100000_26.l0).j);
        trendingShowMobEvent.LJJLL(((C1180010ghg) aCallableS413S0100000_26.l0).j);
        trendingShowMobEvent.LJZ(((C1180010ghg) aCallableS413S0100000_26.l0).w);
        trendingShowMobEvent.LJJLIIJ(0);
        trendingShowMobEvent.LLIIJI(Integer.valueOf(((C1180010ghg) aCallableS413S0100000_26.l0).getWordsNum()));
        trendingShowMobEvent.LJJI("tab_num", String.valueOf(Integer.valueOf(((C1180010ghg) aCallableS413S0100000_26.l0).getTabNum())));
        Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingShowMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS413S0100000_26 aCallableS413S0100000_26) {
        String str;
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LLIIL("guide_search");
        String str2 = "search_order_center";
        if (C1178790gfi.LIZ(((C1180110ghq) aCallableS413S0100000_26.l0).getContext())) {
            str = "search_order_center";
        } else {
            str = "ecommerce";
        }
        trendingShowMobEvent.LJZI(str);
        if (!C1178790gfi.LIZ(((C1180110ghq) aCallableS413S0100000_26.l0).getContext())) {
            str2 = "search_ecommerce";
        }
        trendingShowMobEvent.LJJIJIIJI(str2);
        trendingShowMobEvent.LJJLIIIJ(((C1180110ghq) aCallableS413S0100000_26.l0).j);
        trendingShowMobEvent.LJJLL(((C1180110ghq) aCallableS413S0100000_26.l0).j);
        trendingShowMobEvent.LJZ(((C1180110ghq) aCallableS413S0100000_26.l0).y);
        trendingShowMobEvent.LJJLIIJ(0);
        trendingShowMobEvent.LLIIJI(Integer.valueOf(((C1180110ghq) aCallableS413S0100000_26.l0).getWordsNum()));
        trendingShowMobEvent.LJJI("tab_num", String.valueOf(Integer.valueOf(((C1180110ghq) aCallableS413S0100000_26.l0).getTabNum())));
        Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingShowMobEvent.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS413S0100000_26(Function0 function, Function0<Unit> function0) {
        this.$t = function0;
        if (15 - function0 != 0) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.l0 = function;
        } else {
            this.l0 = function;
        }
    }

    public ACallableS413S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS413S0100000_26(Uri uri, Context context, int i) {
        this.$t = i;
        this.l0 = uri;
    }

    public ACallableS413S0100000_26(Context context, RouteIntent routeIntent, int i) {
        this.$t = i;
        this.l0 = routeIntent;
    }
}
