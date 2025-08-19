package X;

import Y.ARunnableS364S0100000_28;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import t.TimonTransmit;

/* renamed from: X.0kWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1326750kWM implements InterfaceC20176913qO {
    public final /* synthetic */ C1326740kWL a;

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

    public C1326750kWM(C1326740kWL c1326740kWL) {
        this.a = c1326740kWL;
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        C1326840kWV.LIZ.setSurface(this.a.LIZIZ.getSurface());
        TimonTransmit.android_view_View_post(this.a.LIZIZ.getView(), new ARunnableS364S0100000_28(this, 41));
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
