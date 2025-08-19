package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.guide.followlist.FollowListShowTrigger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19507411Dp extends C19304310Xm {
    public static WeakReference<View> LIZLLL;
    public static final C19507411Dp LIZIZ = new C19507411Dp();
    public static final String LIZJ = "TopUserGuideHelperNew";
    public static boolean LJ = true;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C19304310Xm
    public final void LIZIZ(Activity activity, View anchorView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        if (ViewExtensionsKt.LJI(anchorView)) {
            CrashlyticsWrapper.log(LIZJ, "showFollowListEntranceGuide() view is not visible");
            return;
        }
        if (!(activity instanceof LifecycleOwner)) {
            CrashlyticsWrapper.log(LIZJ, "showFollowListEntranceGuide() activity is not LifecycleOwner");
            return;
        }
        LJ = false;
        LIZLLL = new WeakReference<>(anchorView);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_empty", false);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
        FollowListShowTrigger followListShowTrigger = FollowListShowTrigger.LIZ;
        followListShowTrigger.getClass();
        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(followListShowTrigger)}, new ALambdaS869S0100000_38(bundle, 242));
        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity, lifecycleOwner), followListShowTrigger);
    }
}
