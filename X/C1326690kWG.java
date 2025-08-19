package X;

import Y.ARunnableS364S0100000_28;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import t.TimonTransmit;

/* renamed from: X.0kWG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1326690kWG implements InterfaceC20176913qO {
    public final /* synthetic */ C1326670kWE a;

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public C1326690kWG(C1326670kWE c1326670kWE) {
        this.a = c1326670kWE;
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        C1326850kWW.LIZ.setSurface(this.a.LIZIZ.getSurface(), true);
        TimonTransmit.android_view_View_post(this.a.LIZIZ.getView(), new ARunnableS364S0100000_28(this, 38));
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
