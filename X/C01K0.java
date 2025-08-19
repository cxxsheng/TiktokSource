package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("view_inflate_settings")
/* renamed from: X.01K0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K0 {

    @Group(isDefault = true, value = "default")
    public static final C517601tD LIZ = new C517601tD(true, false, false, 0.05f);
    public static C517601tD LIZIZ;

    @JvmStatic
    public static final C517601tD LIZ() {
        C517601tD c517601tD;
        if (LIZIZ == null) {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c517601tD = LIZ;
                C517601tD c517601tD2 = (C517601tD) settingsManager.getValueSafely("view_inflate_settings", C517601tD.class, c517601tD);
                if (c517601tD2 != null) {
                    c517601tD = c517601tD2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.vie53", "g", "java/lang/Throwable", ProfileManager.VERSION);
                c517601tD = LIZ;
            }
            LIZIZ = c517601tD;
        }
        C517601tD c517601tD3 = LIZIZ;
        Intrinsics.checkNotNull(c517601tD3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.settings.ViewInflateConfig");
        return c517601tD3;
    }
}
