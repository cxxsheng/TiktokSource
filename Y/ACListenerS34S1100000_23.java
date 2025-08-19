package Y;

import X.AnonymousClass0958;
import X.C0XNL;
import X.C1002040c4d;
import X.C1002310c54;
import X.C1002440c5H;
import X.C163C;
import X.C207521162i;
import X.C207527162o;
import X.C928903dM;
import X.C978850bTE;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACListenerS34S1100000_23 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS34S1100000_23 aCListenerS34S1100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS34S1100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S1100000_23.class.getName());
            LIZ$0(aCListenerS34S1100000_23, view);
        }
    }

    public static final void onClick$1(ACListenerS34S1100000_23 aCListenerS34S1100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS34S1100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S1100000_23.class.getName());
            LIZ$1(aCListenerS34S1100000_23, view);
        }
    }

    public static final void onClick$2(ACListenerS34S1100000_23 aCListenerS34S1100000_23, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS34S1100000_23, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS34S1100000_23.class.getName());
            LIZ$2(aCListenerS34S1100000_23, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.content.Context] */
    public static void LIZ$0(ACListenerS34S1100000_23 aCListenerS34S1100000_23, View view) {
        String trackParams;
        aCListenerS34S1100000_23.getClass();
        C978850bTE c978850bTE = new C978850bTE(((C1002040c4d) aCListenerS34S1100000_23.l1).getPageType());
        NearbyPendantStruct nearbyPendantStruct = ((C1002040c4d) aCListenerS34S1100000_23.l1).q;
        String simpleName = null;
        if (nearbyPendantStruct != null) {
            trackParams = nearbyPendantStruct.getTrackParams();
        } else {
            trackParams = null;
        }
        c978850bTE.LIZ(0, "resource_entrance_click", trackParams, null);
        final HashMap map = new HashMap();
        Activity topActivity = ActivityStack.getTopActivity();
        ?? r0 = ((C1002040c4d) aCListenerS34S1100000_23.l1).a;
        if (topActivity == null) {
            topActivity = r0;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, aCListenerS34S1100000_23.s0);
        final C1002040c4d c1002040c4d = (C1002040c4d) aCListenerS34S1100000_23.l1;
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0c4b
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                map.put("success", ProfileManager.VERSION);
                C1002040c4d c1002040c4d2 = c1002040c4d;
                C980810bWO c980810bWO = c1002040c4d2.r;
                NearbyPageType pageType = c1002040c4d2.getPageType();
                C1002040c4d c1002040c4d3 = c1002040c4d;
                c980810bWO.LIZIZ("fresh_widget_click", pageType, c1002040c4d3.q, c1002040c4d3.getFeedMode(), map);
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                map.put("success", "0");
                C1002040c4d c1002040c4d2 = c1002040c4d;
                C980810bWO c980810bWO = c1002040c4d2.r;
                NearbyPageType pageType = c1002040c4d2.getPageType();
                C1002040c4d c1002040c4d3 = c1002040c4d;
                c980810bWO.LIZIZ("fresh_widget_click", pageType, c1002040c4d3.q, c1002040c4d3.getFeedMode(), map);
            }
        });
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S1100000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.pen1.NearbyPendantView$onBind$1$1", "com_ss_android_ugc_aweme_bizmodule_common_pendant_NearbyPendantView$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.content.Context] */
    public static void LIZ$1(ACListenerS34S1100000_23 aCListenerS34S1100000_23, View view) {
        String trackParams;
        aCListenerS34S1100000_23.getClass();
        C978850bTE c978850bTE = new C978850bTE(((C1002040c4d) aCListenerS34S1100000_23.l1).getPageType());
        NearbyPendantStruct nearbyPendantStruct = ((C1002040c4d) aCListenerS34S1100000_23.l1).q;
        String simpleName = null;
        if (nearbyPendantStruct != null) {
            trackParams = nearbyPendantStruct.getTrackParams();
        } else {
            trackParams = null;
        }
        c978850bTE.LIZ(0, "resource_entrance_click", trackParams, null);
        final HashMap map = new HashMap();
        Activity topActivity = ActivityStack.getTopActivity();
        ?? r0 = ((C1002040c4d) aCListenerS34S1100000_23.l1).a;
        if (topActivity == null) {
            topActivity = r0;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, aCListenerS34S1100000_23.s0);
        final C1002040c4d c1002040c4d = (C1002040c4d) aCListenerS34S1100000_23.l1;
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0c4c
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                map.put("success", ProfileManager.VERSION);
                C1002040c4d c1002040c4d2 = c1002040c4d;
                C980810bWO c980810bWO = c1002040c4d2.r;
                NearbyPageType pageType = c1002040c4d2.getPageType();
                C1002040c4d c1002040c4d3 = c1002040c4d;
                c980810bWO.LIZIZ("fresh_widget_click", pageType, c1002040c4d3.q, c1002040c4d3.getFeedMode(), map);
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                map.put("success", "0");
                C1002040c4d c1002040c4d2 = c1002040c4d;
                C980810bWO c980810bWO = c1002040c4d2.r;
                NearbyPageType pageType = c1002040c4d2.getPageType();
                C1002040c4d c1002040c4d3 = c1002040c4d;
                c980810bWO.LIZIZ("fresh_widget_click", pageType, c1002040c4d3.q, c1002040c4d3.getFeedMode(), map);
            }
        });
        smartRouteBuildRoute.open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS34S1100000_23.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.pen1.NearbyPendantView$onBind$1$2", "com_ss_android_ugc_aweme_bizmodule_common_pendant_NearbyPendantView$onBind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS34S1100000_23 aCListenerS34S1100000_23, View view) {
        Context context = ((C1002440c5H) aCListenerS34S1100000_23.l1).getContext();
        C1002440c5H c1002440c5H = (C1002440c5H) aCListenerS34S1100000_23.l1;
        String str = aCListenerS34S1100000_23.s0;
        c1002440c5H.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter_from=");
        sb.append(C163C.LIZJ(c1002440c5H.getDitoViewModel()));
        C207527162o c207527162oLIZJ = null;
        String strLIZ = AnonymousClass0958.LIZ(StringsKt__StringsJVMKt.replace$default(str, "enter_from=collection_poi", StringBuilderCache.release(sb), false, 4, (Object) null), "enter_method", "click_poi_list");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        C163C.LIZ(jSONObject, c1002440c5H.getDitoViewModel());
        map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String str2 = c1002440c5H.getDitoViewModel().y.get("life_track_params");
        if (str2 != null) {
            map.put("life_track_params", str2);
        }
        SmartRouter.buildRoute(context, AnonymousClass0958.LIZ(strLIZ, "trace_session_id", iPoiServiceLLJJJJLIIL.generateSession(map))).open();
        C1002440c5H c1002440c5H2 = (C1002440c5H) aCListenerS34S1100000_23.l1;
        c1002440c5H2.getClass();
        DitoViewModel ditoViewModel = c1002440c5H2.getDitoViewModel();
        C928903dM model = c1002440c5H2.getModel();
        String simpleName = null;
        if (model != null) {
            c207527162oLIZJ = model.LIZJ();
        }
        C1002310c54.LIZJ("click_personal_collection", C207521162i.LJI(ditoViewModel, c1002440c5H2, c207527162oLIZJ));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS34S1100000_23.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCategoryCollectCard$setCardClickListener$2$1", "com_ss_android_ugc_aweme_collect_component_DitoPoiCategoryCollectCard$setCardClickListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS34S1100000_23(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
