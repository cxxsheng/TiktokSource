package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.power.ab.TrafficLiveBalanceAB;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11KJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11KJ {
    public static volatile C11KJ LJI;
    public final HashMap<String, String> LIZ = new HashMap<>();
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;

    public C11KJ() {
        new ArrayList();
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = "";
    }

    public static C11KJ LIZ() {
        if (LJI == null) {
            synchronized (C11KJ.class) {
                if (LJI == null) {
                    LJI = new C11KJ();
                }
            }
        }
        return LJI;
    }

    public static void LIZIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_leave_downgrade", 1);
            C1261570ipE.LJFF(C1282220jMX.LJJJJJL, System.currentTimeMillis(), jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.PerformanceHelper", "recodeLevel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(boolean z, boolean z2) {
        int iIntValue = ((Number) TrafficLiveBalanceAB.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue == 4) {
                        if (z2) {
                            C20210913vs.LIZ(PageSessionHandleDelay.DEFAULT, z);
                            return;
                        } else {
                            C20210913vs.LIZ(5000L, z);
                            return;
                        }
                    }
                    return;
                }
                if (z2) {
                    C20210913vs.LIZ(PageSessionHandleDelay.DEFAULT, z);
                    return;
                } else {
                    C20210913vs.LIZ(PageSessionHandleDelay.DEFAULT, z);
                    return;
                }
            }
            if (z2) {
                C20210913vs.LIZ(2500L, z);
                return;
            } else {
                C20210913vs.LIZ(5000L, z);
                return;
            }
        }
        if (z2) {
            C20210913vs.LIZ(2500L, z);
        } else {
            C20210913vs.LIZ(PageSessionHandleDelay.DEFAULT, z);
        }
    }
}
