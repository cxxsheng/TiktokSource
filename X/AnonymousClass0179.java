package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("poi_sendlog_settings")
/* renamed from: X.0179, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0179 {
    public static final int LIZ;

    static {
        Object objCreateFailure;
        int iLIZ;
        LIZ = 1;
        try {
            C343801Ez c343801Ez = (C343801Ez) SettingsManager.getInstance().getValueSafely("poi_sendlog_settings", C343801Ez.class, null);
            if (c343801Ez != null) {
                iLIZ = c343801Ez.LIZ();
            } else {
                iLIZ = 1;
            }
            objCreateFailure = Integer.valueOf(iLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob.ev.set1.PoiSendLogSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 1;
        }
        LIZ = ((Number) objCreateFailure).intValue();
    }
}
