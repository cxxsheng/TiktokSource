package Y;

import X.C0XNL;
import X.C1002310c54;
import X.C160M;
import X.C207521162i;
import X.C207643167a;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.collect.component.PoiCollectStoreView;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACListenerS4S1500000_42 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S1500000_42 aCListenerS4S1500000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S1500000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1500000_42.class.getName());
            LIZ$0(aCListenerS4S1500000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS4S1500000_42 aCListenerS4S1500000_42, View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S1500000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1500000_42.class.getName());
            LIZ$1(aCListenerS4S1500000_42, view);
        }
    }

    public static void LIZ$0(ACListenerS4S1500000_42 aCListenerS4S1500000_42, View view) {
        String str;
        SimplePoiInfoStruct poiInfo = ((PoiSpuStruct) aCListenerS4S1500000_42.l1).getPoiInfo();
        String simpleName = null;
        if (poiInfo != null) {
            DitoViewModel ditoViewModel = (DitoViewModel) aCListenerS4S1500000_42.l2;
            Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
            C207643167a c207643167a = new C207643167a();
            c207643167a.LJII = poiInfo.getPoiId();
            c207643167a.LJIIJ = poiInfo.getPoiName();
            c207643167a.LJIIIIZZ = poiInfo.getPoiBackendType();
            c207643167a.LJJLIIIJJIZ = Boolean.valueOf(C160M.LIZJ(poiInfo.getCityCode()));
            c207643167a.LJII(poiInfo);
            c207643167a.LJIILIIL = "collection_poi";
            Object obj = ditoViewModel.z.get("enter_from");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            c207643167a.LJIILJJIL = str;
            PoiBundle poiBundleLJI = c207643167a.LJI();
            poiBundleLJI.filterOption = C207521162i.LJFF(ditoViewModel);
            poiBundleLJI.sortOption = C207521162i.LJIIIIZZ(ditoViewModel);
            Pair<String, String> pairLJII = C207521162i.LJII(ditoViewModel);
            poiBundleLJI.quickFilterTypeService = pairLJII.getFirst();
            poiBundleLJI.quickFilterTypeClass = pairLJII.getSecond();
            String str2 = aCListenerS4S1500000_42.s0;
            Function1 function1 = (Function1) aCListenerS4S1500000_42.l5;
            poiBundleLJI.enterId = str2;
            Intrinsics.checkNotNull(poiBundleLJI);
            function1.invoke(poiBundleLJI);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((PoiCollectStoreView) aCListenerS4S1500000_42.l3).getContext(), "//poi/detail");
            smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
            smartRouteBuildRoute.open();
            C1002310c54.LIZJ("click_shop_logo", (Map) ((Function0) aCListenerS4S1500000_42.l4).invoke());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1500000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.PoiCollectStoreView$bindData$2", "com_ss_android_ugc_aweme_collect_component_PoiCollectStoreView$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS4S1500000_42 r13, android.view.View r14) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS4S1500000_42.LIZ$1(Y.ACListenerS4S1500000_42, android.view.View):void");
    }

    public ACListenerS4S1500000_42(Object obj, Object obj2, Object obj3, String str, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
        this.l4 = obj4;
        this.l5 = obj5;
    }
}
