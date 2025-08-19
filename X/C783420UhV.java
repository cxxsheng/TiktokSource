package X;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783420UhV {
    public static C19L7 LIZ(C1025120cfr fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Object obj = null;
        try {
            return (C19L7) ViewModelProviders.of(fragment, (ViewModelProvider.Factory) null).get(C19L7.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.uim.avo.fee254", "g", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C19L7) obj;
        }
    }
}
