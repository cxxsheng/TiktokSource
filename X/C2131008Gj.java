package X;

import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2131008Gj {
    public static FeedBottomBtnManagerStateVM LIZ(C1025120cfr fragment) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            objCreateFailure = (FeedBottomBtnManagerStateVM) ViewModelProviders.of(fragment).get(FeedBottomBtnManagerStateVM.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bot1.fra1.mo.fee313", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (FeedBottomBtnManagerStateVM) objCreateFailure;
    }
}
