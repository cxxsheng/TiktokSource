package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("aweme_feed_base_config")
/* renamed from: X.02tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C777202tz {
    public static C778202u9 LIZ;

    static {
        new C777202tz();
        new C778202u9(true, true, false, true, true, 3, 9000L, true, false, 26);
    }

    @JvmStatic
    public static final C778202u9 LIZ() {
        try {
            C778202u9 c778202u9 = LIZ;
            if (c778202u9 != null) {
                return c778202u9;
            }
            C778202u9 c778202u92 = (C778202u9) SettingsManager.getInstance().getValue("aweme_feed_base_config", C778202u9.class);
            if (c778202u92 != null) {
                LIZ = c778202u92;
                return c778202u92;
            }
            return new C778202u9(true, true, false, true, true, 3, 9000L, true, false, 26);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.fee189", "gfebascond", "java/lang/Throwable", ProfileManager.VERSION);
            return new C778202u9(true, true, false, true, true, 3, 9000L, true, false, 26);
        }
    }
}
