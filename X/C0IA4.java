package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.AppContext;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IA4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IA4 extends C0IAU {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final AtomicBoolean LJFF = new AtomicBoolean(false);

    @Override // X.C0IAU
    public final String LIZJ() {
        return "dr_active_result";
    }

    @Override // X.C0IAU
    public final void LIZIZ() {
        super.LIZIZ();
        this.LJFF.set(true);
    }

    @Override // X.C0IAU
    public final boolean LJ() {
        return !this.LJFF.get();
    }

    @Override // X.C0IAU
    public final JSONObject LIZLLL() throws JSONException {
        Context context;
        JSONObject jSONObject = new JSONObject();
        try {
            C0IA1 c0ia1 = C466420IAr.LIZ().LIZ;
            long j = this.LIZIZ;
            long j2 = j - c0ia1.LIZIZ;
            long j3 = j - this.LIZ;
            if (j2 >= TimeUnit.MINUTES.toMillis(30L)) {
                j2 = 0;
            }
            if (j3 < 0) {
                j3 = 0;
            }
            jSONObject.putOpt("duration", Long.valueOf(j2));
            jSONObject.putOpt("duration_activate_request", Long.valueOf(j3));
            jSONObject.putOpt("is_first", Boolean.valueOf(this.LIZJ));
            jSONObject.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(c0ia1.LJIIZILJ));
            jSONObject.putOpt("result", Boolean.valueOf(this.LIZLLL));
            AppContext appContext = C466210I9w.LIZIZ;
            if (appContext != null) {
                context = appContext.getContext();
            } else {
                context = null;
            }
            jSONObject.putOpt("is_new_user_mode", Boolean.valueOf(DeviceRegisterManager.isNewUserMode(context)));
            jSONObject.putOpt("is_auto_activated", Boolean.valueOf(this.LJ));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.mon.im.DrActiveResultMonitor", "gp", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
