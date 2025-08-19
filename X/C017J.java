package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("ip_mapping_location_settings")
/* renamed from: X.017J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017J {

    @Group(isDefault = true)
    public static final C01FW LIZ = new C01FW();

    public static C01FW LIZ() {
        C01FW c01fw;
        try {
            c01fw = (C01FW) SettingsManager.getInstance().getValueSafely("ip_mapping_location_settings", C01FW.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.set1.ipm1", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c01fw != null) {
            return c01fw;
        }
        Result.m1866constructorimpl(null);
        return LIZ;
    }
}
