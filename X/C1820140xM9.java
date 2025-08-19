package X;

import android.view.View;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$1;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$2;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl$showNotification$3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820140xM9 implements InterfaceC1827170xXU {
    public final /* synthetic */ NotificationWidget LIZ;

    public final View LIZ() {
        return this.LIZ.LIZJ();
    }

    public final long LIZIZ() {
        return this.LIZ.LIZLLL();
    }

    public final int LIZJ() {
        return this.LIZ.LJ();
    }

    public final boolean LIZLLL() {
        this.LIZ.LJI();
        return false;
    }

    public final void LJ() {
        this.LIZ.getClass();
    }

    public final boolean LJFF() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC1827170xXU
    public final boolean isShowing() {
        return this.LIZ.isShowing();
    }

    @Override // X.InterfaceC1827170xXU
    public final void onBind() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC1827170xXU
    public final void onDismiss() {
        this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC1827170xXU
    public final void onShow() {
        this.LIZ.onShow();
    }

    public C1820140xM9(NotificationWidget notificationWidget) {
        this.LIZ = notificationWidget;
    }

    public final void LJI(XrtcImProxyImpl$showNotification$1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.b = block;
    }

    public final void LJII(XrtcImProxyImpl$showNotification$2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.c = block;
    }

    public final void LJIIIIZZ(XrtcImProxyImpl$showNotification$3 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.d = block;
    }
}
