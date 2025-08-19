package X;

import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper;
import com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.06Xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1667006Xx implements C06FZ, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C06FZ
    public final Class<? extends Widget> LIZIZ() {
        return VSRoomLandscapeResetPlayerViewWidget.class;
    }

    @Override // X.C06FZ
    public final void LIZ() {
        IGestureViewManager iGestureViewManager = VSGestureViewManagerHelper.LIZ;
        if (iGestureViewManager != null) {
            IGestureViewManager.DefaultImpls.resetPlayerView$default(iGestureViewManager, null, 1, null);
        }
    }

    @Override // X.C06FZ
    public final boolean LIZJ(DataCenter dataCenter) {
        return C06JP.LIZ(dataCenter);
    }
}
