package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("intent_scheme_intercept_config")
/* renamed from: X.01I8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I8 {

    @Group
    public static final C0A9I[] LIZ = new C0A9I[0];

    public static C0A9I[] LIZ() {
        try {
            Object value = SettingsManager.getInstance().getValue("intent_scheme_intercept_config", C0A9I[].class);
            Intrinsics.checkNotNull(value);
            return (C0A9I[]) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.set1.int96", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
