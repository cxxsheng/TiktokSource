package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0XJV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XJV {
    public final /* synthetic */ SideBarNestedScrollView LIZ;

    public C0XJV(SideBarNestedScrollView sideBarNestedScrollView) {
        this.LIZ = sideBarNestedScrollView;
    }

    public final void LIZ(boolean z) {
        SideBarNestedScrollView sideBarNestedScrollView = this.LIZ;
        sideBarNestedScrollView.d = z;
        if (z) {
            if (!sideBarNestedScrollView.c) {
                sideBarNestedScrollView.c = true;
                sideBarNestedScrollView.getScrollCountTimer().cancel();
                this.LIZ.setScrollSate(1);
                return;
            }
            return;
        }
        if (!sideBarNestedScrollView.c) {
            return;
        }
        sideBarNestedScrollView.c = false;
        CountDownTimer scrollCountTimer = sideBarNestedScrollView.getScrollCountTimer();
        if (scrollCountTimer != null) {
            CallbackContextCarrier.captureAndSet(scrollCountTimer);
        }
        scrollCountTimer.start();
    }
}
