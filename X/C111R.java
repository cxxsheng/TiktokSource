package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.following.popview.FollowingPopViewTrigger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111R, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C111R {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, LifecycleOwner owner) {
        AFLambdaS396S0000000_38 block = AFLambdaS396S0000000_38.get$arr$(191);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(block, "block");
        if (C19465710yy.LIZ() && C111Q.LIZJ() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerPopView isUsingCache = ");
            sb.append(C111Q.LJIIIIZZ);
            CrashlyticsWrapper.log("SelfFollowingPopViewManager", StringBuilderCache.release(sb));
            if (C111Q.LJIIIIZZ) {
                return;
            }
        }
        C112J.LIZJ.getClass();
        C112I c112i = new C112I(context, owner);
        block.invoke(c112i);
        PopViewManager.LJIIJJI(new C112J(c112i), FollowingPopViewTrigger.LIZ);
    }
}
