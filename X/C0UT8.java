package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("live_prestream_extend_circulate")
/* renamed from: X.0UT8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UT8 {
    public static final C0UT8 LIZ = new C0UT8();

    @Group(isDefault = true, value = "默认开启")
    public static final C0UT9 LIZIZ = new C0UT9();

    public static C0UT9 LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0UT9 c0ut9 = LIZIZ;
            C0UT9 c0ut92 = (C0UT9) settingsManager.getValueSafely("live_prestream_extend_circulate", C0UT9.class, c0ut9);
            if (c0ut92 != null) {
                return c0ut92;
            }
            return c0ut9;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.set.liv416", "gext3areset", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZIZ;
        }
    }
}
