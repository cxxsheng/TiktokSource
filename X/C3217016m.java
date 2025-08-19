package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("im_incentive_private_msg_card_error_opt")
/* renamed from: X.016m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3217016m {
    @JvmStatic
    public static final boolean LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_incentive_private_msg_card_error_opt", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.private.set1.ImIncentivePrivateMsgCardErrorOpt", "enaopt", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }
}
