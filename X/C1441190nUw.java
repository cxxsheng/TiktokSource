package X;

import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserRootFragment;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;

/* renamed from: X.0nUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441190nUw {
    public static ChooseLimitUserRootFragment LIZ(StartLiveVisibilityContext startLiveVisibilityContext, int i, boolean z, StartLiveViewModel startLiveViewModel) {
        boolean z2;
        ChooseLimitUserRootFragment chooseLimitUserRootFragment = new ChooseLimitUserRootFragment();
        chooseLimitUserRootFragment.visibilityContext = startLiveVisibilityContext;
        chooseLimitUserRootFragment.mType = i;
        chooseLimitUserRootFragment.startLiveViewModel = startLiveViewModel;
        chooseLimitUserRootFragment.mIsSecretUser = z;
        if (i == 127) {
            z2 = true;
        } else {
            z2 = false;
        }
        chooseLimitUserRootFragment.isTrial = z2;
        return chooseLimitUserRootFragment;
    }
}
