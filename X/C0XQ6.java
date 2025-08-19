package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.aweme.sidebar.ui.ProfileSideBarStretchScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0XQ6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQ6 {
    public final /* synthetic */ ProfileSideBarStretchScrollView LIZ;

    public C0XQ6(ProfileSideBarStretchScrollView profileSideBarStretchScrollView) {
        this.LIZ = profileSideBarStretchScrollView;
    }

    public final void LIZ(boolean z) {
        ProfileSideBarStretchScrollView profileSideBarStretchScrollView = this.LIZ;
        profileSideBarStretchScrollView.g = z;
        if (z) {
            if (!profileSideBarStretchScrollView.f) {
                profileSideBarStretchScrollView.f = true;
                profileSideBarStretchScrollView.getScrollCountTimer().cancel();
                this.LIZ.setScrollSate(1);
                return;
            }
            return;
        }
        if (!profileSideBarStretchScrollView.f) {
            return;
        }
        profileSideBarStretchScrollView.f = false;
        CountDownTimer scrollCountTimer = profileSideBarStretchScrollView.getScrollCountTimer();
        if (scrollCountTimer != null) {
            CallbackContextCarrier.captureAndSet(scrollCountTimer);
        }
        scrollCountTimer.start();
    }
}
