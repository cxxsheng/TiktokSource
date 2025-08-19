package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0i6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1234040i6p implements Runnable {
    public static final RunnableC1234040i6p a = new RunnableC1234040i6p();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        DmtStatusView dmtStatusView;
        WeakReference<DmtStatusView> weakReference = C1234050i6q.LIZIZ;
        DmtStatusView dmtStatusView2 = null;
        if (weakReference != null) {
            dmtStatusView2 = weakReference.get();
        }
        if (dmtStatusView2 instanceof C566090M2a) {
            View viewLIZ = ((C566090M2a) dmtStatusView2).LIZ(2);
            if (viewLIZ instanceof DmtDefaultView) {
                C1234050i6q.LJII = false;
                DmtDefaultView dmtDefaultView = (DmtDefaultView) viewLIZ;
                dmtDefaultView.LJIIJJI(C1234050i6q.LJ);
                dmtDefaultView.LJIIIZ(C1234050i6q.LIZLLL);
            }
        }
        WeakReference<DmtStatusView> weakReference2 = C1234050i6q.LIZJ;
        if (weakReference2 != null && (dmtStatusView = weakReference2.get()) != null) {
            View statusView = dmtStatusView.getStatusView(2);
            if (statusView instanceof DmtDefaultView) {
                C1234050i6q.LJIIIIZZ = false;
                DmtDefaultView dmtDefaultView2 = (DmtDefaultView) statusView;
                dmtDefaultView2.LJIIJJI(C1234050i6q.LJI);
                dmtDefaultView2.LJIIIZ(C1234050i6q.LJFF);
            }
        }
    }
}
