package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140930fge {
    public static final boolean LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean zIsAnyDialogShowing = false;
        try {
            zIsAnyDialogShowing = DialogShowingManager.Companion.getInstance(activity).isAnyDialogShowing(false);
            return zIsAnyDialogShowing;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.dyn29", "isany1disho5", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return zIsAnyDialogShowing;
        }
    }

    public static final void LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        InterceptVideoPlayImpl.LIZJ().LIZIZ(z, "", "dynamic_pop_view", (FragmentActivity) context, false, false, null);
    }
}
