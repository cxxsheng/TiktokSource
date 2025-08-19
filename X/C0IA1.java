package X;

import android.content.Context;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.AppContext;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IA1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IA1 extends C0IAU {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final AtomicBoolean LJIIL = new AtomicBoolean(false);
    public final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public final AtomicBoolean LJIILJJIL = new AtomicBoolean(false);
    public final AtomicInteger LJIILL = new AtomicInteger(0);
    public Throwable LJIILLIIL = null;
    public int LJIIZILJ = 0;
    public int LJIJ = -1;

    @Override // X.C0IAU
    public final void LIZ() {
        this.LJIJ = -1;
    }

    @Override // X.C0IAU
    public final String LIZJ() {
        return "dr_register_result";
    }

    @Override // X.C0IAU
    public final void LIZIZ() {
        super.LIZIZ();
        if (this.LJIILLIIL != null) {
            this.LJIIL.set(true);
        }
        if (this.LJIIJ) {
            this.LJIILIIL.set(true);
        }
        if (this.LJIIJJI) {
            this.LJIILJJIL.set(true);
        }
    }

    @Override // X.C0IAU
    public final boolean LJ() {
        if (this.LJIIL.get() && this.LJIILIIL.get() && this.LJIILJJIL.get()) {
            return false;
        }
        return true;
    }

    @Override // X.C0IAU
    public final JSONObject LIZLLL() throws JSONException {
        String stackTraceString;
        Context context;
        JSONObject jSONObject = new JSONObject();
        try {
            long j = this.LIZ - C466210I9w.LJIJJLI;
            long j2 = this.LIZJ - this.LIZIZ;
            long j3 = this.LJ;
            long j4 = this.LIZLLL;
            long j5 = j3 - j4;
            long j6 = this.LJFF - j4;
            long j7 = this.LJII - this.LJI;
            TimeUnit timeUnit = TimeUnit.MINUTES;
            if (j2 >= timeUnit.toMillis(15L)) {
                j2 = 0;
            }
            if (j5 >= timeUnit.toMillis(15L)) {
                j5 = 0;
            }
            if (j7 >= timeUnit.toMillis(15L)) {
                j2 = 0;
            }
            if (j >= timeUnit.toMillis(15L)) {
                j = 0;
            }
            if (j6 >= timeUnit.toMillis(15L)) {
                j6 = 0;
            }
            jSONObject.putOpt("duration", Long.valueOf(j2 + j5 + j7 + j));
            jSONObject.putOpt("duration_business_to_sdk_init", Long.valueOf(j));
            jSONObject.putOpt("duration_sdk_init", Long.valueOf(j2));
            jSONObject.putOpt("duration_dr_request", Long.valueOf(j5));
            jSONObject.putOpt("duration_dr_params_request", Long.valueOf(j6));
            jSONObject.putOpt("duration_did_callback", Long.valueOf(j7));
            jSONObject.putOpt("retry_count", Integer.valueOf(this.LJIILL.get()));
            jSONObject.putOpt("is_first", Boolean.valueOf(this.LJIIIIZZ));
            jSONObject.putOpt("did_change", Boolean.valueOf(this.LJIIIZ));
            jSONObject.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(this.LJIIZILJ));
            jSONObject.putOpt("result", Boolean.valueOf(this.LJIIJ));
            jSONObject.putOpt("egdi_result", Boolean.valueOf(this.LJIIJJI));
            jSONObject.putOpt("request_type", Integer.valueOf(this.LJIJ));
            Throwable th = this.LJIILLIIL;
            if (th != null) {
                stackTraceString = Log.getStackTraceString(th);
            } else {
                stackTraceString = "";
            }
            jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceString);
            AppContext appContext = C466210I9w.LIZIZ;
            if (appContext != null) {
                context = appContext.getContext();
            } else {
                context = null;
            }
            jSONObject.putOpt("is_new_user_mode", Boolean.valueOf(DeviceRegisterManager.isNewUserMode(context)));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.mon.im.DrRegisterResultMonitor", "gp", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
