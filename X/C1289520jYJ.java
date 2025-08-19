package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("fps_drop_frame_settings")
/* renamed from: X.0jYJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289520jYJ {
    public static final C1289520jYJ LIZ = new C1289520jYJ();

    @Group(english = "default", isDefault = true, value = "default")
    public static final C1289530jYK LIZIZ = new C1289530jYK(true, new C1289550jYM(1, 3, 7, 14), new C1289560jYN(0, 1, 1, 1), new C962130b2G(10, 300000, 5000, 0.25d), 3);
    public static C1289530jYK LIZJ;

    @JvmStatic
    public static final int LIZIZ() {
        Integer numValueOf;
        C1289550jYM c1289550jYMLIZIZ = LIZ.LIZ().LIZIZ();
        if (c1289550jYMLIZIZ != null) {
            numValueOf = Integer.valueOf(c1289550jYMLIZIZ.LIZIZ());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    @JvmStatic
    public static final int LIZJ() {
        Integer numValueOf;
        C1289550jYM c1289550jYMLIZIZ = LIZ.LIZ().LIZIZ();
        if (c1289550jYMLIZIZ != null) {
            numValueOf = Integer.valueOf(c1289550jYMLIZIZ.LIZJ());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    public final C1289530jYK LIZ() {
        C1289530jYK c1289530jYK;
        C1289530jYK c1289530jYK2 = LIZJ;
        if (c1289530jYK2 != null) {
            Intrinsics.checkNotNull(c1289530jYK2);
            return c1289530jYK2;
        }
        synchronized (this) {
            if (LIZJ == null) {
                try {
                    c1289530jYK = (C1289530jYK) SettingsManager.getInstance().getValue("fps_drop_frame_settings", C1289530jYK.class);
                    if (c1289530jYK == null) {
                        c1289530jYK = LIZIZ;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fp.fps4", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    c1289530jYK = LIZIZ;
                }
                LIZJ = c1289530jYK;
            }
        }
        C1289530jYK c1289530jYK3 = LIZJ;
        if (c1289530jYK3 == null) {
            return LIZIZ;
        }
        return c1289530jYK3;
    }
}
