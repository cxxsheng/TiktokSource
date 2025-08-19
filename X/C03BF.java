package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

@SettingsKey("nita_inflate_settings")
/* renamed from: X.03BF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BF {

    @Group(isDefault = true, value = "default")
    public static final C03BG LIZ;
    public static C03BG LIZIZ;

    static {
        new C03BF();
        LIZ = new C03BG(true, 0.05f);
    }

    @JvmStatic
    public static final C03BG LIZ() {
        C03BG c03bg;
        if (LIZIZ == null) {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c03bg = LIZ;
                C03BG c03bg2 = (C03BG) settingsManager.getValueSafely("nita_inflate_settings", C03BG.class, c03bg);
                if (c03bg2 != null) {
                    c03bg = c03bg2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.nit4", "g", "java/lang/Throwable", ProfileManager.VERSION);
                c03bg = LIZ;
            }
            LIZIZ = c03bg;
        }
        C03BG c03bg3 = LIZIZ;
        Intrinsics.checkNotNull(c03bg3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.settings.NitaInflateConfig");
        return c03bg3;
    }

    @JvmStatic
    public static final boolean LIZIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Random.Default.nextFloat() < LIZ().LIZJ()) {
            return true;
        }
        return false;
    }
}
