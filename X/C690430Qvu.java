package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690430Qvu {
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        CommentVideoModel commentVideoModel;
        if (shortVideoContext.LJLLLL() || C701330RWe.LJIJI(shortVideoContext) || (((commentVideoModel = shortVideoContext.s) != null && commentVideoModel.getType() == 5) || !CreativeLoginDSLKt.LJFF() || !C2268221DjV.LIZ().LJLIIIL().LJIIIZ(shortVideoContext))) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        Object objCreateFailure;
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        InterfaceC698510RLi interfaceC698510RLiLJLJJLL;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        try {
            boolean z = false;
            if (C690440Qvv.LIZ.LIZ() && LIZ(shortVideoContext) && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (interfaceC698510RLiLJLJJLL = interfaceC765020TsvLIZ.LJLJJLL()) != null && !interfaceC698510RLiLJLJJLL.LJ()) {
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.rec1.sma34.sma35", "supnescalonpre9", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}
