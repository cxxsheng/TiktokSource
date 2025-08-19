package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("gc_sample_settings")
/* renamed from: X.01Ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356301Ju {

    @Group(isDefault = true, value = "default")
    public static final C356401Jv LIZ = new C356401Jv(true, 0.5f, 0.05f);
    public static C356401Jv LIZIZ;

    @JvmStatic
    public static final C356401Jv LIZ() {
        C356401Jv c356401Jv;
        if (LIZIZ == null) {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c356401Jv = LIZ;
                C356401Jv c356401Jv2 = (C356401Jv) settingsManager.getValueSafely("gc_sample_settings", C356401Jv.class, c356401Jv);
                if (c356401Jv2 != null) {
                    c356401Jv = c356401Jv2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gc.gcs", "g", "java/lang/Throwable", ProfileManager.VERSION);
                c356401Jv = LIZ;
            }
            LIZIZ = c356401Jv;
        }
        C356401Jv c356401Jv3 = LIZIZ;
        Intrinsics.checkNotNull(c356401Jv3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.gc.GcSampleConfig");
        return c356401Jv3;
    }
}
