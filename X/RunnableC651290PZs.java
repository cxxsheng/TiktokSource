package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.DragLinearLayout;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0PZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC651290PZs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ KtvRoomViewManager a;

    public RunnableC651290PZs(KtvRoomViewManager ktvRoomViewManager) {
        this.a = ktvRoomViewManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height;
        DragLinearLayout dragLinearLayout;
        KtvRoomViewManager ktvRoomViewManager = this.a;
        KtvInteractElementWidget ktvInteractElementWidget = ktvRoomViewManager.W;
        if (ktvInteractElementWidget != null) {
            int i = ktvRoomViewManager.b1;
            RecyclerView recyclerView = ktvRoomViewManager.A;
            if (recyclerView != null) {
                height = recyclerView.getHeight();
            } else {
                height = 0;
            }
            int i2 = i - height;
            View view = ktvInteractElementWidget.contentView;
            if (view != null && (dragLinearLayout = (DragLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l1w)) != null) {
                dragLinearLayout.setBottomEdget(i2);
            }
        }
    }
}
