package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("notify_naked_user_bind_phone")
/* renamed from: X.01Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C351201Hv {
    public static final C351301Hw LIZ = new C351301Hw(1, 168);

    public static C351301Hw LIZ() {
        try {
            Object value = SettingsManager.getInstance().getValue("notify_naked_user_bind_phone", C351301Hw.class);
            Intrinsics.checkNotNull(value);
            return (C351301Hw) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.rem15.rem24", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
