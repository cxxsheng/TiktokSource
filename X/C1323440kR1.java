package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;

/* renamed from: X.0kR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323440kR1 implements InterfaceC20176913qO {
    public final /* synthetic */ C13ZT a;

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
        throw null;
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

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        if (this.a.b.LIZIZ() == 1) {
            ISimplifyPlayer iSimplifyPlayer = this.a.a;
            if (iSimplifyPlayer != null) {
                iSimplifyPlayer.LJIIJ(null);
                return;
            }
            return;
        }
        this.a.b.LIZIZ();
    }

    public C1323440kR1(C13ZT c13zt) {
        this.a = c13zt;
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) throws NumberFormatException {
        if (this.a.b.LIZIZ() == 1) {
            if (this.a.b.LJIILL()) {
                this.a.b.LJIIL();
            }
        } else {
            this.a.b.LIZIZ();
        }
        C13ZT c13zt = this.a;
        if (c13zt.g) {
            c13zt.g = false;
            c13zt.LIZJ(c13zt.d, c13zt.h);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) throws NumberFormatException {
        onSurfaceAvailable(i, i2);
    }
}
