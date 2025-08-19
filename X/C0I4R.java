package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.SecureRandom;
import org.json.JSONObject;

/* renamed from: X.0I4R, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I4R {
    public final SecureRandom LIZ = new SecureRandom();

    public abstract String LIZ();

    public abstract JSONObject LIZIZ();

    public abstract int LIZJ();

    public final void LIZLLL() {
        if (this.LIZ.nextInt(100) >= LIZJ()) {
            C0HQY.LJFF("[event] ", LIZ() + " 被采样，不上报埋点");
            return;
        }
        try {
            JSONObject jSONObjectLIZIZ = LIZIZ();
            String strLIZ = LIZ();
            if (jSONObjectLIZIZ != null) {
                jSONObjectLIZIZ.putOpt("params_for_special", "uc_login");
                jSONObjectLIZIZ.putOpt("sdk_version_code", 360);
                jSONObjectLIZIZ.putOpt("sdk_version_name", "0.0.3-rc.10");
                C0I4Y c0i4y = C0I50.LIZ.LIZ.LJIIIIZZ;
                if (c0i4y != null) {
                    jSONObjectLIZIZ.putOpt("device_id", c0i4y.getDeviceId());
                }
                jSONObjectLIZIZ.putOpt("tag", "kite");
            }
            C0I4Y c0i4y2 = C0I50.LIZ.LIZ.LJIIIIZZ;
            if (c0i4y2 != null) {
                c0i4y2.LIZJ(strLIZ, jSONObjectLIZIZ);
            }
            if (C0HQY.LJ()) {
                C0HQY.LIZ("[event] ", "埋点数据: " + strLIZ + ", " + jSONObjectLIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.mon.AbsMonitor", "r", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
