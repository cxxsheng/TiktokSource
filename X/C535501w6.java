package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.01w6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C535501w6 {
    public static C1153140g0L LIZ(FragmentActivity fragmentActivity) {
        Object objCreateFailure;
        Object obj = null;
        if (fragmentActivity == null) {
            return null;
        }
        try {
            objCreateFailure = (C1153140g0L) ViewModelProviders.of(fragmentActivity).get(C1153140g0L.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sch.cam21.ver.sch19", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C1153140g0L) obj;
    }
}
