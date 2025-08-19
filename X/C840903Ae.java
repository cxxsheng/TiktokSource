package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.03Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C840903Ae {
    public static C19422310ry LIZ(Fragment fragment) {
        Object objCreateFailure;
        Object obj = null;
        if (fragment == null || fragment.getActivity() == null || !fragment.isAdded() || fragment.isDetached()) {
            return null;
        }
        try {
            objCreateFailure = (C19422310ry) ViewModelProviders.of(fragment).get(C19422310ry.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee198", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C19422310ry) obj;
    }
}
