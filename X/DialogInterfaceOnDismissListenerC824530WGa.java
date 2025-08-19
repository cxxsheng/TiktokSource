package X;

import android.content.DialogInterface;
import android.view.View;
import com.bytedance.android.gamecp.business.gamedetail.view.OrderCancelTipsDialog;
import com.bytedance.android.gamecp.common.track.GamecpTracker;

/* renamed from: X.0WGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class DialogInterfaceOnDismissListenerC824530WGa implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener {
    public final /* synthetic */ OrderCancelTipsDialog a;

    public DialogInterfaceOnDismissListenerC824530WGa(OrderCancelTipsDialog orderCancelTipsDialog) {
        this.a = orderCancelTipsDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILJJIL(this.a);
        DialogInterface.OnDismissListener onDismissListener = this.a.mDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        OrderCancelTipsDialog orderCancelTipsDialog = this.a;
        View view = orderCancelTipsDialog.mContentView;
        if (view != null) {
            orderCancelTipsDialog.initTrack(view);
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILL(this.a);
        DialogInterface.OnShowListener onShowListener = this.a.mShowListener;
        if (onShowListener != null) {
            onShowListener.onShow(dialogInterface);
        }
    }
}
