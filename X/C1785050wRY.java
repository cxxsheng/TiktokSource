package X;

import android.graphics.SurfaceTexture;

/* renamed from: X.0wRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785050wRY extends SurfaceTexture {
    public final InterfaceC1785170wRk LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;

    @Override // android.graphics.SurfaceTexture
    public final void releaseTexImage() {
        super.releaseTexImage();
    }

    @Override // android.graphics.SurfaceTexture
    public final void finalize() throws Throwable {
        if (!this.LIZJ) {
            this.LIZ.decRef();
            this.LIZJ = true;
        }
        super.finalize();
    }

    @Override // android.graphics.SurfaceTexture
    public final void release() {
        if (!this.LIZJ) {
            this.LIZ.decRef();
            this.LIZJ = true;
        }
        super.release();
    }

    public C1785050wRY(InterfaceC1785170wRk interfaceC1785170wRk) {
        super(interfaceC1785170wRk.lock());
        this.LIZIZ = true;
        this.LIZJ = false;
        interfaceC1785170wRk.addRef();
        this.LIZ = interfaceC1785170wRk;
        interfaceC1785170wRk.unlock();
    }
}
