package X;

import com.bytedance.android.livesdk.floatwindow.IViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;

/* renamed from: X.0nwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1458110nwE implements InterfaceC441020HAz {
    public final /* synthetic */ LiveFloatWindow LIZ;

    public final void LIZ() {
        LiveFloatWindow liveFloatWindow = this.LIZ;
        if (!liveFloatWindow.LIZIZ.LJIJJLI) {
            liveFloatWindow.hide();
        }
        IViewStateListener iViewStateListener = this.LIZ.LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onBackToDestop();
        }
    }

    public C1458110nwE(LiveFloatWindow liveFloatWindow) {
        this.LIZ = liveFloatWindow;
    }
}
