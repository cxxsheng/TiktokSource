package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0OWY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWY {
    public static boolean LIZ;
    public static Boolean LIZIZ;

    public static boolean LIZIZ() {
        C0OWZ c0owz;
        boolean z;
        try {
            c0owz = (C0OWZ) C19871112iA.LIZ.fromJson((String) EComABUtils.getLiveSettingValue("saas_live_rank_score_degrade_config", ""), C0OWZ.class);
            if (c0owz == null) {
                c0owz = new C0OWZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecd5", "hialanifosaa2slivstr3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            c0owz = new C0OWZ();
        }
        Double d = (Double) EComABUtils.getLiveSettingValue("live_device_model_overall_score", Double.valueOf(0.0d));
        double dLIZIZ = c0owz.LIZIZ();
        double dLIZ = c0owz.LIZ();
        if (d.doubleValue() > 0.0d && dLIZIZ <= d.doubleValue() && d.doubleValue() <= dLIZ) {
            z = true;
        } else {
            z = false;
        }
        if (c0owz.LIZJ() && z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ() {
        /*
            java.lang.Boolean r0 = X.C0OWY.LIZIZ
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            boolean r0 = LIZIZ()
            if (r0 != 0) goto L33
            boolean r0 = LIZ()
            if (r0 != 0) goto L33
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r0 = "ecom_cart_anim_degrade_enable"
            java.lang.Object r2 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getLiveSettingValue(r0, r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.String r0 = "live_ecom_animation_degrade_strategy_switch"
            java.lang.Object r1 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getLiveSettingValue(r0, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L3f
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L3f
        L33:
            r1 = 1
        L34:
            boolean r0 = X.C0OXC.LJFF
            if (r0 == 0) goto L3e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            X.C0OWY.LIZIZ = r0
        L3e:
            return r1
        L3f:
            r1 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OWY.LIZJ():boolean");
    }

    public static boolean LIZ() {
        C0OWZ c0owz;
        boolean zBooleanValue;
        IStrategyService strategyService;
        LiveData decision;
        Map map;
        Boolean bool;
        try {
            c0owz = (C0OWZ) C19871112iA.LIZ.fromJson((String) EComABUtils.getLiveSettingValue("live_low_score_degrade_config", ""), C0OWZ.class);
            if (c0owz == null) {
                c0owz = new C0OWZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecd5", "hialanifolivstr3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            c0owz = new C0OWZ();
        }
        if (c0owz.LIZJ()) {
            Double d = (Double) EComABUtils.getLiveSettingValue("live_device_model_overall_score", Double.valueOf(0.0d));
            double dLIZIZ = c0owz.LIZIZ();
            double dLIZ = c0owz.LIZ();
            if (d.doubleValue() > 0.0d && dLIZIZ <= d.doubleValue() && d.doubleValue() <= dLIZ) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null && (decision = strategyService.getDecision("live_ui_degrade", new LinkedHashMap())) != null && (map = (Map) decision.getValue()) != null && (bool = (Boolean) map.get("hide_ecom")) != null) {
                zBooleanValue = bool.booleanValue();
            }
            if (zBooleanValue) {
                return true;
            }
        }
        if (!LIZ) {
            return false;
        }
        return true;
    }
}
