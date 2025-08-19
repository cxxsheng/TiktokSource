package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.feed.service.IFeedComponentService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433270Gs6 {
    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZ(Context context, Fragment fragment, String str) {
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (str != null) {
                try {
                    IFeedComponentService iFeedComponentServiceLIZ = FeedComponentServiceImpl.LIZ();
                    if (fragment != null) {
                        childFragmentManager = fragment.getChildFragmentManager();
                    } else {
                        childFragmentManager = null;
                    }
                    iFeedComponentServiceLIZ.LJIIIZ(context, str, childFragmentManager);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.add23", "opdis8ur", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
