package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726090STk {
    public static final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void LIZIZ(View view) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(view.performHapticFeedback(0));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ed.tr.ut.ViewExtKt", "saf1per1hapfee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    public static final void LIZJ(View view) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(view.performHapticFeedback(0, 2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ed.tr.ut.ViewExtKt", "saf1per1hapfee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }
}
