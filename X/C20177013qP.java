package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13qP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20177013qP implements InterfaceC20176913qO {
    public static final C20177013qP a = new C20177013qP();
    public static final CopyOnWriteArrayList<InterfaceC20176913qO> b = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
        throw null;
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        throw null;
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        Iterator<InterfaceC20176913qO> it = b.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceDestroyed(interfaceC20093313cu, surface);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        Iterator<InterfaceC20176913qO> it = b.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceTextureUpdated(interfaceC20093313cu, surfaceTexture);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        Iterator<InterfaceC20176913qO> it = b.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceAvailable(interfaceC20093313cu, surface, i, i2);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        Iterator<InterfaceC20176913qO> it = b.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceTextureSizeChanged(interfaceC20093313cu, surface, i, i2);
        }
    }
}
