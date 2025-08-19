package X;

import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783410UhU {
    public static final FeedItemFragmentVM LIZ(C1025120cfr c1025120cfr) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(c1025120cfr, "<this>");
        try {
            objCreateFailure = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.vie1.FeedItemFragmentVMKt", "viewModels", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (FeedItemFragmentVM) objCreateFailure;
    }
}
