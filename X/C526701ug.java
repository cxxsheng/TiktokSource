package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C526701ug {
    @JvmStatic
    public static C526801uh LIZ(FragmentActivity fragmentActivity) {
        Object objCreateFailure;
        Object obj = null;
        if (fragmentActivity == null) {
            return null;
        }
        try {
            objCreateFailure = (C526801uh) ViewModelProviders.of(fragmentActivity).get(C526801uh.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.uti.com352", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C526801uh) obj;
    }
}
