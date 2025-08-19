package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* renamed from: X.13qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20176913qO {
    void onSurfaceAvailable(int i, int i2);

    void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2);

    void onSurfaceDestroyed();

    void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface);

    void onSurfaceTextureSizeChanged(int i, int i2);

    void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2);

    void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);
}
