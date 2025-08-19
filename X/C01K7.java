package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("jianying_token_pattern")
/* renamed from: X.01K7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K7 {

    @Group(isDefault = true)
    public static final C1324670kT0 LIZ = new C1324670kT0();

    public static C1324670kT0 LIZ() {
        Object objCreateFailure;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            objCreateFailure = LIZ;
            C1324670kT0 c1324670kT0 = (C1324670kT0) settingsManager.getValueSafely("jianying_token_pattern", C1324670kT0.class, objCreateFailure);
            if (c1324670kT0 != null) {
                objCreateFailure = c1324670kT0;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.vid270", "va", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1324670kT0 c1324670kT02 = (C1324670kT0) objCreateFailure;
        if (c1324670kT02 == null) {
            return LIZ;
        }
        return c1324670kT02;
    }
}
