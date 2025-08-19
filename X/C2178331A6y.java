package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("scalpel_error_traffic_config")
/* renamed from: X.1A6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178331A6y {
    public static C2372461HnF LIZ;

    @Group(isDefault = true)
    public static final C2372461HnF LIZIZ = new C2372461HnF();

    public static boolean LIZIZ() {
        if (LIZ().LJI() && C1261570ipE.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static C2372461HnF LIZ() {
        C2372461HnF c2372461HnF;
        C2372461HnF c2372461HnF2 = LIZ;
        if (c2372461HnF2 != null) {
            Intrinsics.checkNotNull(c2372461HnF2);
            return c2372461HnF2;
        }
        try {
            ABManager aBManager = ABManager.getInstance();
            c2372461HnF = LIZIZ;
            C2372461HnF c2372461HnF3 = (C2372461HnF) aBManager.getValueSafely(true, "scalpel_error_traffic_config", 31744, C2372461HnF.class, c2372461HnF);
            if (c2372461HnF3 != null) {
                c2372461HnF = c2372461HnF3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.mon.TrafficErrorConfigExperiment", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            c2372461HnF = LIZIZ;
        }
        LIZ = c2372461HnF;
        Intrinsics.checkNotNull(c2372461HnF);
        return c2372461HnF;
    }
}
