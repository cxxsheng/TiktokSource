package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0IAU, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IAU {
    public void LIZ() {
    }

    public abstract String LIZJ();

    public abstract JSONObject LIZLLL();

    public boolean LJ() {
        return true;
    }

    public C0IAU() {
        new AtomicBoolean(false);
    }

    public void LIZIZ() {
        C0I94 c0i94 = C0I92.LJIJI;
        if (c0i94 != null) {
            c0i94.onDeviceRegisterEvent(LIZJ(), LIZLLL());
        }
    }

    public final void LJFF() {
        Context context;
        if (!LJ()) {
            return;
        }
        try {
            JSONObject jSONObjectLIZLLL = LIZLLL();
            LIZJ();
            if (jSONObjectLIZLLL != null) {
                jSONObjectLIZLLL.putOpt("params_for_special", "uc_login");
                AppContext appContext = C466210I9w.LIZIZ;
                if (appContext != null) {
                    context = appContext.getContext();
                } else {
                    context = null;
                }
                jSONObjectLIZLLL.putOpt("cdid", C465980I8z.LIZ(context));
            }
            LIZIZ();
            LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.mon.AbsMonitor", "r", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
