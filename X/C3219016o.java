package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("teen_creation_interact_sticker")
/* renamed from: X.016o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3219016o {
    public static final boolean LIZ;

    static {
        Object objCreateFailure;
        boolean zBooleanValue = true;
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("teen_creation_interact_sticker", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.com12.set1.TeenFlashMobSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        LIZ = zBooleanValue;
    }
}
