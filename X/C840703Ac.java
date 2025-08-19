package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C840703Ac {
    @JvmStatic
    public static C1044210dAe LIZ(Fragment fragment) {
        Object objCreateFailure;
        Object obj = null;
        if (fragment == null) {
            return null;
        }
        try {
            objCreateFailure = (C1044210dAe) ViewModelProviders.of(fragment).get(C1044210dAe.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.uti.com345", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1044210dAe) obj;
    }
}
