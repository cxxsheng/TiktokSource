package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C538901we {
    @JvmStatic
    public static C539001wf LIZ(FragmentActivity activity) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            objCreateFailure = (C539001wf) ViewModelProviders.of(activity).get(C539001wf.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.vie11.com7.ecd12", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C539001wf) objCreateFailure;
    }
}
