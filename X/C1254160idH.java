package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0idH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254160idH {
    public static final /* synthetic */ int LIZJ = 0;
    public int LIZ = 1;
    public String LIZIZ = "";

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJsonObject().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rule_agreement_version", this.LIZ);
            jSONObject.put("sdk_version_when_tfe_config_update", this.LIZIZ);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.ControlConfig", "toJsonObject$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return jSONObject;
        }
    }
}
