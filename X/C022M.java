package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("flame_config")
/* renamed from: X.022M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022M {

    @Group
    public static final C022N LIZ = new C022N(0, 0, false, null, null, null, null, false, null, false, false, false, false, false, null, 32767, null);

    public static C022N LIZ() {
        C022N c022n;
        try {
            c022n = (C022N) SettingsManager.getInstance().getValueSafely("flame_config", C022N.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot16.fla22.fla23", "g", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c022n != null) {
            return c022n;
        }
        Result.m1866constructorimpl(null);
        return new C022N(0, 0L, false, null, null, null, null, false, null, false, false, false, false, false, null, 32767, null);
    }
}
