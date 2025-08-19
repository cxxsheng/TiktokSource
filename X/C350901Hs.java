package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("guide_bind_mobile_alert")
/* renamed from: X.01Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350901Hs {
    public static final C351001Ht LIZ = new C351001Ht(0, 0);

    public static C351001Ht LIZ() {
        try {
            Object value = SettingsManager.getInstance().getValue("guide_bind_mobile_alert", C351001Ht.class);
            Intrinsics.checkNotNull(value);
            return (C351001Ht) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.rem15.gui13", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
