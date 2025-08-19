package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.aweme.sidebar.ui.ProfileSideBarNestedScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0XQ3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQ3 {
    public final /* synthetic */ ProfileSideBarNestedScrollView LIZ;

    public C0XQ3(ProfileSideBarNestedScrollView profileSideBarNestedScrollView) {
        this.LIZ = profileSideBarNestedScrollView;
    }

    public final void LIZ(boolean z) {
        ProfileSideBarNestedScrollView profileSideBarNestedScrollView = this.LIZ;
        profileSideBarNestedScrollView.d = z;
        if (z) {
            if (!profileSideBarNestedScrollView.c) {
                profileSideBarNestedScrollView.c = true;
                profileSideBarNestedScrollView.getScrollCountTimer().cancel();
                this.LIZ.setScrollSate(1);
                return;
            }
            return;
        }
        if (!profileSideBarNestedScrollView.c) {
            return;
        }
        profileSideBarNestedScrollView.c = false;
        CountDownTimer scrollCountTimer = profileSideBarNestedScrollView.getScrollCountTimer();
        if (scrollCountTimer != null) {
            CallbackContextCarrier.captureAndSet(scrollCountTimer);
        }
        scrollCountTimer.start();
    }
}
