package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.03Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C843403Bd {
    public static C846603Cj LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        try {
            return (C846603Cj) ViewModelProviders.of(fragmentActivity).get(C846603Cj.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.pe.vi.DetailFirstFrameViewModel$Companion", "g", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
