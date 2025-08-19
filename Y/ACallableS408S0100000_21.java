package Y;

import X.AbstractC20793016Ib;
import X.C0YBY;
import X.C0YWK;
import X.C0Z0A;
import X.C0Z8H;
import X.C0Z8L;
import X.C0Z8S;
import X.C0ZA5;
import X.C1168140gOX;
import X.C1178580gfN;
import X.C1182040gkx;
import X.C1193230h30;
import X.C1564560qhv;
import X.C16EO;
import X.C1972707hK;
import X.C1975207hj;
import X.C19818112Zc;
import X.C21400218iD;
import X.C2194708c2;
import X.C861680XkR;
import X.C862750XmA;
import X.C864930Xpg;
import X.C873970YAe;
import X.C874150YAw;
import X.C877980YPp;
import X.C881150Yak;
import X.C882800YdP;
import X.C884720YgV;
import X.C895250YxU;
import X.C898510Z6o;
import X.InterfaceC1992507kW;
import android.os.Handler;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.PreloadStrategy;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplateConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadSettings;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper;
import com.ss.android.ugc.aweme.discover.lynx.mob.SearchLynxCardShowEvent;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchBaseAwemeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAddGeneralMobForVideoExp;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.GeneralMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowVideoMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.super_brand.holder.SearchAdCommodityBrandVideoViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACallableS408S0100000_21 implements Callable {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        FollowFeedTagLayout2 followFeedTagLayout2 = ((C864930Xpg) aCallableS408S0100000_21.l0).i;
        if (followFeedTagLayout2 != null) {
            followFeedTagLayout2.LJI();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$5(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        ((AbstractC20793016Ib) aCallableS408S0100000_21.l0).post();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        ((AbstractC20793016Ib) aCallableS408S0100000_21.l0).post();
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        AdLandPagePreloadServiceImpl.LJIILL().LIZLLL();
        PreloadAdWebHelper.LIZ.LJII(SearchAdDataUtils.extractAwemeRawAdListInCachalot(((C898510Z6o) aCallableS408S0100000_21.l0).getBusinessData()));
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final C2194708c2 c2194708c2 = (C2194708c2) aCallableS408S0100000_21.l0;
        handlerMain.post(new Runnable() { // from class: X.0aAo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0a21
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1153.LIZJ("video_play_page", "video_feed");
                        }
                    });
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        FollowStatisticsServiceImpl.LJJI().LJIJJ(((SearchAdCommodityBrandVideoViewHolder) aCallableS408S0100000_21.l0).b, "general_search");
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        AdLandPagePreloadServiceImpl.LJIILL().LIZLLL();
        PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
        List list = (List) aCallableS408S0100000_21.l0;
        Intrinsics.checkNotNull(list);
        preloadAdWebHelper.LJII(SearchAdDataUtils.extractAwemeRawAdList(list));
        return null;
    }

    public static final Object call$8(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        C884720YgV c884720YgV = ((C882800YdP) aCallableS408S0100000_21.l0).LJIIIZ;
        if (c884720YgV != null) {
            C0YWK c0ywk = c884720YgV.LJ;
            if (c0ywk != null) {
                c0ywk.loadMore();
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$13(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        String strZk1;
        String strKl1;
        String strLl1;
        C1182040gkx c1182040gkx = ((C0Z8S) aCallableS408S0100000_21.l0).a;
        if (c1182040gkx != null) {
            strZk1 = c1182040gkx.Zk1();
        } else {
            strZk1 = null;
        }
        C1182040gkx c1182040gkx2 = ((C0Z8S) aCallableS408S0100000_21.l0).a;
        if (c1182040gkx2 != null) {
            strKl1 = c1182040gkx2.kl1();
        } else {
            strKl1 = null;
        }
        C1182040gkx c1182040gkx3 = ((C0Z8S) aCallableS408S0100000_21.l0).a;
        if (c1182040gkx3 != null) {
            strLl1 = c1182040gkx3.ll1();
        } else {
            strLl1 = null;
        }
        C0Z0A.LJFF(strZk1, strKl1, strLl1, null);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS408S0100000_21 aCallableS408S0100000_21) throws ExecutionException, InterruptedException {
        String str = SearchApi.LIZ;
        C881150Yak param = (C881150Yak) aCallableS408S0100000_21.l0;
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            SearchApi.RealApi realApiLIZ = SearchApi.LIZ();
            String str2 = param.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            SearchBaseAwemeList searchBaseAwemeList = realApiLIZ.searchUrlAwemeListFuture(str2, param.LIZJ, param.LIZIZ).get();
            Intrinsics.checkNotNullExpressionValue(searchBaseAwemeList, "get(...)");
            return searchBaseAwemeList;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchUrlAwemeList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$14(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        JSONObject jSONObject = (JSONObject) aCallableS408S0100000_21.l0;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "search_scroll_info");
        }
        if (DynamicTool.LIZIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, jSONObject.get(next).toString());
            }
            TraceEvent.endSection(0L, "search_scroll_info", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        IPreLoadService iPreLoadService;
        if (((Boolean) SearchTemplatePreloadSettings.LIZ.getValue()).booleanValue() && (iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class)) != null) {
            for (SearchTemplateConfig searchTemplateConfig : (List) aCallableS408S0100000_21.l0) {
                String schema = searchTemplateConfig.getSchema();
                if (schema == null) {
                    schema = "";
                }
                PreloadStrategy preloadStrategy = new PreloadStrategy();
                preloadStrategy.setPriority(searchTemplateConfig.getPriority());
                preloadStrategy.setTemplateStrategy(searchTemplateConfig.getTemplateStrategy());
                iPreLoadService.preload(schema, preloadStrategy, AFLambdaS434S0000000_21.get$arr$(19));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        AwemeRawAd awemeRawAd;
        Long creativeId;
        String string;
        SearchDynamicPatch dynamicPatch = ((SearchMixFeed) aCallableS408S0100000_21.l0).getDynamicPatch();
        if (dynamicPatch != null && (awemeRawAd = dynamicPatch.getAwemeRawAd()) != null && (creativeId = awemeRawAd.getCreativeId()) != null && (string = creativeId.toString()) != null) {
            C19818112Zc c19818112ZcLIZ = C21400218iD.LIZIZ().LIZ("result_ad", "receive", string, awemeRawAd.getLogExtra(), null, null);
            c19818112ZcLIZ.LIZLLL(MiPushMessage.KEY_TOPIC, "refer");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ad_rit", 40016);
            linkedHashMap.put("pricing_type", 2);
            linkedHashMap.put(Scene.SCENE_SERVICE, "14");
            c19818112ZcLIZ.LIZ(linkedHashMap);
            c19818112ZcLIZ.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        String openUrl;
        String microAppUrl;
        List<Aweme> list = (List) aCallableS408S0100000_21.l0;
        if (list == null) {
            return null;
        }
        for (Aweme aweme : list) {
            if (C1564560qhv.LIZLLL(aweme)) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    openUrl = awemeRawAdLIZIZ.getOpenUrl();
                } else {
                    openUrl = null;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    microAppUrl = awemeRawAdLIZIZ2.getMicroAppUrl();
                } else {
                    microAppUrl = null;
                }
                if (BdpApiUtils.isAppBrandSchema(openUrl)) {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(openUrl);
                } else if (BdpApiUtils.isAppBrandSchema(microAppUrl)) {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(microAppUrl);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        String schema;
        int iLIZIZ = C1193230h30.LIZIZ((DynamicPatch) aCallableS408S0100000_21.l0, false);
        if ((iLIZIZ == 1 || iLIZIZ == 4) && C1193230h30.LIZ((DynamicPatch) aCallableS408S0100000_21.l0)) {
            iLIZIZ = 6;
        }
        SearchLynxCardShowEvent searchLynxCardShowEvent = new SearchLynxCardShowEvent((DynamicPatch) aCallableS408S0100000_21.l0);
        searchLynxCardShowEvent.LJIJJ = Integer.valueOf(iLIZIZ);
        Intrinsics.checkNotNull(searchLynxCardShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.lynx.mob.BaseCardShowEvent");
        DynamicPatch dynamicPatch = (DynamicPatch) aCallableS408S0100000_21.l0;
        if (dynamicPatch == null || (schema = dynamicPatch.getSchema()) == null) {
            schema = "";
        }
        searchLynxCardShowEvent.LJIJJLI = schema;
        Intrinsics.checkNotNull(searchLynxCardShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.discover.lynx.mob.BaseCardShowEvent");
        searchLynxCardShowEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        JSONObject jSONObject = new JSONObject();
        LynxCardLoadDurationHelper lynxCardLoadDurationHelper = (LynxCardLoadDurationHelper) aCallableS408S0100000_21.l0;
        if (lynxCardLoadDurationHelper.LIZJ.LJJJIL() == 0) {
            lynxCardLoadDurationHelper.LJ(jSONObject);
            LynxCardLoadDurationHelper.LJFF(lynxCardLoadDurationHelper.LJFF, jSONObject);
            LynxCardLoadDurationHelper.LJFF(lynxCardLoadDurationHelper.LJI, jSONObject);
        }
        lynxCardLoadDurationHelper.LIZJ.LJIJJLI(lynxCardLoadDurationHelper.LJII);
        SearchJson searchJson = SearchJson.LIZ;
        C895250YxU c895250YxU = lynxCardLoadDurationHelper.LIZJ;
        searchJson.getClass();
        ExtKt.merge(jSONObject, SearchJson.LIZ(null, c895250YxU), false);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_lynx_card_load_duration_ssr", jSONObject, "com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper", "com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper$sendForSSR$1", "call", "()V", "0");
        ApmAgent.monitorEvent("search_lynx_card_load_duration_ssr", ((LynxCardLoadDurationHelper) aCallableS408S0100000_21.l0).LIZJ(), jSONObject, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$18(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        String str;
        String strLIZIZ;
        int iLJJIJIIJIL;
        C0YBY c0yby = (C0YBY) aCallableS408S0100000_21.l0;
        c0yby.getClass();
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
        String str2 = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
        } else {
            str = iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ;
        }
        String str3 = "personal_homepage";
        if (C1168140gOX.LJIIIZ(c0yby.f2557J.getSearchEnterParam())) {
            if (c1178580gfN.LIZ() != null) {
                iLJJIJIIJIL = c1178580gfN.LIZ().LJJIJIIJIL();
            } else {
                iLJJIJIIJIL = 0;
            }
            C0ZA5.LIZ.getClass();
            strLIZIZ = C0ZA5.LIZIZ(((TabFeedModel) C0ZA5.LIZ(true).get(iLJJIJIIJIL)).getTabType());
        } else if (C1168140gOX.LJIIL(c0yby.f2557J.getSearchEnterParam())) {
            strLIZIZ = "others_homepage_work";
            str3 = "others_homepage";
        } else if (!C1168140gOX.LJIIZILJ(c0yby.f2557J.getSearchEnterParam())) {
            strLIZIZ = "";
            str3 = "";
        } else {
            strLIZIZ = "personal_homepage_history";
        }
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(c0yby.K);
        searchResultShowMobEventLIZJ.LJJIJIIJI(str3);
        searchResultShowMobEventLIZJ.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(((Aweme) c0yby.a).getRequestId()));
        searchResultShowMobEventLIZJ.LJLI(C16EO.LIZIZ((Aweme) c0yby.a));
        searchResultShowMobEventLIZJ.LJJZ(str);
        searchResultShowMobEventLIZJ.LJJZZI(strLIZIZ);
        searchResultShowMobEventLIZJ.LJLLI("0");
        searchResultShowMobEventLIZJ.LJZ(UGCMonitor.TYPE_VIDEO);
        if (((Aweme) c0yby.a).getAwemeType() == -11) {
            str2 = "recommend";
        }
        searchResultShowMobEventLIZJ.LJJI("with_feature", str2);
        Intrinsics.checkNotNull(searchResultShowMobEventLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(((Aweme) c0yby.a).awemePosition));
        searchResultShowMobEventLIZJ.post();
        return null;
    }

    public static final Object call$20(ACallableS408S0100000_21 aCallableS408S0100000_21) throws JSONException {
        long jLongValue;
        long jLongValue2;
        int i;
        Set<Map.Entry> setLIZIZ = C874150YAw.LIZIZ(((C877980YPp) aCallableS408S0100000_21.l0).LIZIZ);
        JSONObject jSONObjectLIZ = ((C877980YPp) aCallableS408S0100000_21.l0).LIZ.LIZ();
        for (Map.Entry entry : setLIZIZ) {
            JSONObject jSONObject = new JSONObject();
            C873970YAe c873970YAe = (C873970YAe) entry.getValue();
            Long lLIZIZ = c873970YAe.LIZIZ("create_view_start", "create_view_end");
            Long lLIZIZ2 = c873970YAe.LIZIZ("setup_view_start", "setup_view_end");
            Long lLIZIZ3 = c873970YAe.LIZIZ("update_props_start", "update_props_end");
            Long lLIZIZ4 = c873970YAe.LIZIZ("update_props_end", "update_layout_end");
            JSONObject jSONObject2 = new JSONObject();
            long jLongValue3 = -1;
            if (lLIZIZ != null && lLIZIZ2 != null) {
                jLongValue = lLIZIZ.longValue() + lLIZIZ2.longValue();
            } else {
                jLongValue = -1;
            }
            jSONObject2.put("duration_create_view", jLongValue);
            if (lLIZIZ3 != null) {
                jLongValue2 = lLIZIZ3.longValue();
            } else {
                jLongValue2 = -1;
            }
            jSONObject2.put("duration_update_props", jLongValue2);
            if (lLIZIZ4 != null) {
                jLongValue3 = lLIZIZ4.longValue();
            }
            jSONObject2.put("duration_update_layout", jLongValue3);
            if (lLIZIZ == null) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject2.put("is_reuse", i);
            jSONObject2.put("element_type", c873970YAe.LIZIZ);
            ExtKt.merge(jSONObject, jSONObject2, false);
            ExtKt.merge(jSONObject, jSONObjectLIZ, false);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_element_performance", jSONObject, "com.ss.android.ugc.aweme.xsearch.monitor.SearchElementPerfEventTracker", "com.ss.android.ugc.aweme.xsearch.monitor.SearchElementPerfEventTracker$end$1", "call", "()V", "0");
        }
        C874150YAw.LIZ(((C877980YPp) aCallableS408S0100000_21.l0).LIZIZ);
        ((C877980YPp) aCallableS408S0100000_21.l0).LIZ.LIZIZ();
        ((C877980YPp) aCallableS408S0100000_21.l0).LIZIZ = -1;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$19(ACallableS408S0100000_21 aCallableS408S0100000_21) {
        String str;
        String str2;
        String str3;
        String strLJIIIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        String strLJJLIIJ = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            str = "";
        } else {
            str = iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ;
        }
        ((C0YBY) aCallableS408S0100000_21.l0).getClass();
        C0YBY c0yby = (C0YBY) aCallableS408S0100000_21.l0;
        SearchResultShowVideoMobEvent searchResultShowVideoMobEvent = new SearchResultShowVideoMobEvent((Aweme) c0yby.a, c0yby.K);
        searchResultShowVideoMobEvent.LJJIJIIJI("search_result");
        searchResultShowVideoMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(((Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a).getRequestId()));
        searchResultShowVideoMobEvent.LJJZ(str);
        C0YBY c0yby2 = (C0YBY) aCallableS408S0100000_21.l0;
        searchResultShowVideoMobEvent.LJLI(c0yby2.C2((Aweme) c0yby2.a));
        searchResultShowVideoMobEvent.LJJIJIL(C16EO.LIZIZ((Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a));
        searchResultShowVideoMobEvent.LJJLIIJ(Integer.valueOf(((C0YBY) aCallableS408S0100000_21.l0).K.LJIIZILJ));
        searchResultShowVideoMobEvent.LJLIL(SearchAdDataService.LJI().getAdExtraData(C16EO.LIZIZ((Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a)));
        Aweme aweme = (Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a;
        if (aweme == null || !C1975207hj.LIZ(aweme) || !C861680XkR.LIZ()) {
            str2 = "";
        } else {
            str2 = "video_ad_qianchuan";
        }
        searchResultShowVideoMobEvent.LJZ(str2);
        Aweme aweme2 = (Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a;
        if (aweme2 == null || !C1975207hj.LIZ(aweme2) || !C861680XkR.LIZ()) {
            str3 = "";
        } else {
            str3 = "ad";
        }
        searchResultShowVideoMobEvent.LJLZ(str3);
        Aweme aweme3 = (Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a;
        if (aweme3 == null || !C1975207hj.LIZ(aweme3) || !C861680XkR.LIZ()) {
            strLJIIIZ = "";
        } else {
            strLJIIIZ = EcommerceService.CC.getOrCrash().LJIIIZ(aweme3);
        }
        searchResultShowVideoMobEvent.LJLILLLLZI(strLJIIIZ);
        Aweme aweme4 = (Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a;
        if (aweme4 != null && C1975207hj.LIZ(aweme4) && C861680XkR.LIZ()) {
            strLJJLIIJ = EcommerceService.CC.getOrCrash().LJJLIIJ(aweme4);
        }
        searchResultShowVideoMobEvent.LJLIIL(strLJJLIIJ);
        searchResultShowVideoMobEvent.LJJIJ(((Aweme) ((C0YBY) aCallableS408S0100000_21.l0).a).getDcmInfo(), false);
        searchResultShowVideoMobEvent.LJ("btm_id", EventTrackingUtils.getBtmMobParam("c451763.d0", ((C0YBY) aCallableS408S0100000_21.l0).itemView), InterfaceC1992507kW.LIZ);
        searchResultShowVideoMobEvent.post();
        if (SearchAddGeneralMobForVideoExp.isOpen) {
            GeneralMobEvent generalMobEvent = new GeneralMobEvent("general_show");
            generalMobEvent.cloneParams(searchResultShowVideoMobEvent);
            generalMobEvent.post();
            return null;
        }
        return null;
    }

    public static final Object call$21(ACallableS408S0100000_21 aCallableS408S0100000_21) throws JSONException {
        JsonPrimitive asJsonPrimitive;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("binding_cost", ((C0Z8H) aCallableS408S0100000_21.l0).LJIIIZ);
        jSONObject.put("attach_cost", ((C0Z8H) aCallableS408S0100000_21.l0).LJIIJ);
        jSONObject.put("measure_cost", ((C0Z8H) aCallableS408S0100000_21.l0).LJIIJJI);
        jSONObject.put("layout_cost", ((C0Z8H) aCallableS408S0100000_21.l0).LJIIL);
        C0Z8H c0z8h = (C0Z8H) aCallableS408S0100000_21.l0;
        jSONObject.put("total_cost", c0z8h.LJIIIZ + c0z8h.LJIIJ + c0z8h.LJIIJJI + c0z8h.LJIIL + c0z8h.LJIILIIL);
        jSONObject.put("tab_type", ((C0Z8H) aCallableS408S0100000_21.l0).LIZ);
        jSONObject.put("render_type", ((C0Z8H) aCallableS408S0100000_21.l0).LIZLLL);
        jSONObject.put("card_create_cost", ((C0Z8H) aCallableS408S0100000_21.l0).LJIILIIL);
        jSONObject.put("is_scrolling", ((C0Z8H) aCallableS408S0100000_21.l0).LJIILJJIL);
        jSONObject.put("single_card_type", ((C0Z8H) aCallableS408S0100000_21.l0).LIZIZ);
        jSONObject.put("single_item_type", ((C0Z8H) aCallableS408S0100000_21.l0).LJIILL);
        jSONObject.put("card_type_name", ((C0Z8H) aCallableS408S0100000_21.l0).LJIILLIIL);
        jSONObject.put("card_name", ((C0Z8H) aCallableS408S0100000_21.l0).LJIIZILJ);
        RecyclerView.ViewHolder viewHolder = ((C0Z8H) aCallableS408S0100000_21.l0).LJ;
        String simpleName = null;
        if (viewHolder != null) {
            simpleName = viewHolder.getClass().getSimpleName();
        }
        jSONObject.put("single_card_class", simpleName);
        jSONObject.put("is_refresh", ((C0Z8H) aCallableS408S0100000_21.l0).LJFF);
        jSONObject.put("is_pre_bound", ((C0Z8H) aCallableS408S0100000_21.l0).LJIJJ);
        jSONObject.put("is_pre_created", ((C0Z8H) aCallableS408S0100000_21.l0).LJIJI);
        jSONObject.put("is_forecast_data", ((C0Z8H) aCallableS408S0100000_21.l0).LJIJJLI);
        jSONObject.put("chunk_result_status", ((C0Z8H) aCallableS408S0100000_21.l0).LJIL);
        jSONObject.put("position", ((C0Z8H) aCallableS408S0100000_21.l0).LIZJ);
        for (Map.Entry entry : ((HashMap) ((C0Z8H) aCallableS408S0100000_21.l0).LJII).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        SearchResultShowEvent searchResultShowEvent = C0Z8L.d;
        if (searchResultShowEvent != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_first_search", searchResultShowEvent.LJJLJ);
            jSONObject2.put("trigger", searchResultShowEvent.LJJJLL);
            JsonObject jsonObject = searchResultShowEvent.LJJLIIIJ;
            if (jsonObject != null && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("query_tags")) != null && asJsonPrimitive.isString()) {
                jSONObject2.put("query_tags", asJsonPrimitive.getAsString());
                jSONObject.put("query_tags", asJsonPrimitive.getAsString());
            }
            jSONObject.put("refresh_context", jSONObject2);
        }
        jSONObject.put("card_data_size", ((C0Z8H) aCallableS408S0100000_21.l0).LJJ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_data_bind", jSONObject, "com.ss.android.ugc.aweme.search.monitor.card.CardBindEventMonitor", "com.ss.android.ugc.aweme.search.monitor.card.CardBindEventMonitor$onCardBindDone$1$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS408S0100000_21 r23) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS408S0100000_21.call$3(Y.ACallableS408S0100000_21):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS408S0100000_21 r31) {
        /*
            Method dump skipped, instructions count: 1329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS408S0100000_21.call$1(Y.ACallableS408S0100000_21):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0425  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$10(Y.ACallableS408S0100000_21 r26) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS408S0100000_21.call$10(Y.ACallableS408S0100000_21):java.lang.Object");
    }

    public ACallableS408S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS408S0100000_21(C0YBY c0yby, int i) {
        this.$t = i;
        if (18 - i != 0) {
            this.l0 = c0yby;
        } else {
            this.l0 = c0yby;
        }
    }
}
