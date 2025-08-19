package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.07rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2034507rI {
    public static C1296840jk7 LIZ(FragmentActivity fragmentActivity) {
        Object objCreateFailure;
        Object obj = null;
        if (fragmentActivity == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = (C1296840jk7) ViewModelProviders.of(fragmentActivity).get(C1296840jk7.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.backpress.BackPressRegister$Companion", "gins1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1296840jk7) obj;
    }
}
