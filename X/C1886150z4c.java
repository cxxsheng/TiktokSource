package X;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageutils.BitmapUtil;

/* renamed from: X.0z4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886150z4c implements InterfaceC1890070zAw {
    public int LIZ = -1;
    public CloseableReference<Bitmap> LIZIZ;

    @Override // X.InterfaceC1890070zAw
    public final void LIZ(int i, CloseableReference closeableReference, ImageFormat imageFormat, boolean z) {
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized CloseableReference LJ() {
        return CloseableReference.cloneOrNull(this.LIZIZ);
    }

    public final synchronized void LJII() {
        CloseableReference.closeSafely(this.LIZIZ);
        this.LIZIZ = null;
        this.LIZ = -1;
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized int getSizeInBytes() {
        int sizeInBytes;
        CloseableReference<Bitmap> closeableReference = this.LIZIZ;
        if (closeableReference != null) {
            sizeInBytes = BitmapUtil.getSizeInBytes(closeableReference.get());
        } else {
            sizeInBytes = 0;
        }
        return sizeInBytes;
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized CloseableReference LJFF(ImageFormat imageFormat, boolean z) {
        try {
        } finally {
            LJII();
        }
        return CloseableReference.cloneOrNull(this.LIZIZ);
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized void LIZIZ(int i, ImageFormat imageFormat, boolean z) {
        LJII();
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized CloseableReference<Bitmap> LIZLLL(int i, ImageFormat imageFormat, boolean z) {
        if (this.LIZ == i) {
            return CloseableReference.cloneOrNull(this.LIZIZ);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    @Override // X.InterfaceC1890070zAw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJI(int r2, com.facebook.imageformat.ImageFormat r3, boolean r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.LIZ     // Catch: java.lang.Throwable -> L12
            if (r2 != r0) goto Lf
            com.facebook.common.references.CloseableReference<android.graphics.Bitmap> r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L12
            boolean r0 = com.facebook.common.references.CloseableReference.isValid(r0)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            monitor-exit(r1)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886150z4c.LJI(int, com.facebook.imageformat.ImageFormat, boolean):boolean");
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized void LIZJ(int i, CloseableReference closeableReference, ImageFormat imageFormat, boolean z) {
        if (closeableReference != null) {
            if (this.LIZIZ != null && ((Bitmap) closeableReference.get()).equals(this.LIZIZ.get())) {
                return;
            }
            CloseableReference.closeSafely(this.LIZIZ);
            this.LIZIZ = CloseableReference.cloneOrNull(closeableReference);
            this.LIZ = i;
            return;
        }
        CloseableReference.closeSafely(this.LIZIZ);
        this.LIZIZ = CloseableReference.cloneOrNull(closeableReference);
        this.LIZ = i;
        return;
    }
}
