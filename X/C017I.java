package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("poi_et_settings")
/* renamed from: X.017I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017I {
    public static final int LIZ;

    static {
        Object objCreateFailure;
        int iLIZ;
        LIZ = 1;
        try {
            C343701Ey c343701Ey = (C343701Ey) SettingsManager.getInstance().getValueSafely("poi_et_settings", C343701Ey.class, null);
            if (c343701Ey != null) {
                iLIZ = c343701Ey.LIZ();
            } else {
                iLIZ = 1;
            }
            objCreateFailure = Integer.valueOf(iLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob.ev.set1.PoiEtSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 1;
        }
        LIZ = ((Number) objCreateFailure).intValue();
    }
}
