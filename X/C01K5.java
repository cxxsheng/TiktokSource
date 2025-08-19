package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("compliance_six_elements_v2")
/* renamed from: X.01K5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K5 {

    @Group(isDefault = true)
    public static final C01K6 LIZ = new C01K6(ProfileManager.VERSION, "0");

    public static C01K6 LIZ() {
        Object objCreateFailure;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            objCreateFailure = LIZ;
            C01K6 c01k6 = (C01K6) settingsManager.getValueSafely("compliance_six_elements_v2", C01K6.class, objCreateFailure);
            if (c01k6 != null) {
                objCreateFailure = c01k6;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.ui.vid42.ut.com230", "va", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C01K6 c01k62 = (C01K6) objCreateFailure;
        if (c01k62 == null) {
            return LIZ;
        }
        return c01k62;
    }
}
