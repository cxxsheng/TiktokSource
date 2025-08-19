package X;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imageutils.BitmapUtil;

/* renamed from: X.0z9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889280z9f implements InterfaceC1890070zAw {
    public static final Class<?> LJI = C1889280z9f.class;
    public final C1889290z9g LIZ;
    public final C1889270z9e LIZIZ;
    public final boolean LIZJ;
    public final SparseArray<CloseableReference<CloseableImage>> LIZLLL;
    public CloseableReference<CloseableImage> LJ;
    public int LJFF;

    @Override // X.InterfaceC1890070zAw
    public final synchronized CloseableReference LJ() {
        return LJII(CloseableReference.cloneOrNull(this.LJ));
    }

    public final synchronized int LJIIJ() {
        int iLJIIIZ;
        iLJIIIZ = 0;
        for (int i = 0; i < this.LIZLLL.size(); i++) {
            iLJIIIZ += LJIIIZ(this.LIZLLL.valueAt(i));
        }
        return iLJIIIZ;
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized int getSizeInBytes() {
        return LJIIIZ(this.LJ) + LJIIJ();
    }

    public static CloseableReference<CloseableImage> LJIIIIZZ(CloseableReference<Bitmap> closeableReference) {
        return CloseableReference.of(new CloseableStaticBitmap(closeableReference, ImmutableQualityInfo.FULL_QUALITY, 0));
    }

    public static int LJIIIZ(CloseableReference<CloseableImage> closeableReference) {
        if (!CloseableReference.isValid(closeableReference)) {
            return 0;
        }
        CloseableImage closeableImage = closeableReference.get();
        if (!(closeableImage instanceof CloseableBitmap)) {
            return 0;
        }
        return BitmapUtil.getSizeInBytes(((CloseableBitmap) closeableImage).getUnderlyingBitmap());
    }

    public static CloseableReference<Bitmap> LJII(CloseableReference<CloseableImage> closeableReference) {
        CloseableStaticBitmap closeableStaticBitmap;
        try {
            if (CloseableReference.isValid(closeableReference) && (closeableReference.get() instanceof CloseableStaticBitmap) && (closeableStaticBitmap = (CloseableStaticBitmap) closeableReference.get()) != null) {
                return closeableStaticBitmap.cloneUnderlyingBitmapReference();
            }
            CloseableReference.closeSafely(closeableReference);
            return null;
        } finally {
            CloseableReference.closeSafely(closeableReference);
        }
    }

    public final synchronized void LJIIJJI(int i) {
        CloseableReference<CloseableImage> closeableReference = this.LIZLLL.get(i);
        if (closeableReference != null) {
            this.LIZLLL.delete(i);
            CloseableReference.closeSafely(closeableReference);
            FLog.v(LJI, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i), this.LIZLLL);
        }
    }

    public C1889280z9f(C1889290z9g c1889290z9g, boolean z) {
        this.LJFF = -1;
        this.LIZ = c1889290z9g;
        this.LIZIZ = new C1889270z9e(new SimpleCacheKey("Sample"), new C1889260z9d());
        this.LIZJ = z;
        this.LIZLLL = new SparseArray<>();
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized CloseableReference LJFF(ImageFormat imageFormat, boolean z) {
        if (DefaultImageFormats.isHeifFormatAnimated(imageFormat) && z) {
            return null;
        }
        if (!this.LIZJ) {
            return null;
        }
        return LJII(this.LIZ.getForReuse());
    }

    public C1889280z9f(C1889290z9g c1889290z9g, C1889270z9e c1889270z9e, boolean z) {
        this.LJFF = -1;
        this.LIZ = c1889290z9g;
        this.LIZIZ = c1889270z9e;
        this.LIZJ = z;
        this.LIZLLL = new SparseArray<>();
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized CloseableReference<Bitmap> LIZLLL(int i, ImageFormat imageFormat, boolean z) {
        if (DefaultImageFormats.isHeifFormatAnimated(imageFormat) && z) {
            return this.LIZIZ.get(i);
        }
        if (this.LIZ.contains(i)) {
            return LJII(this.LIZ.get(i));
        }
        return LJII(CloseableReference.cloneOrNull(this.LIZLLL.get(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a A[Catch: all -> 0x0027, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0009, B:11:0x001a, B:9:0x0012), top: B:20:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // X.InterfaceC1890070zAw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJI(int r2, com.facebook.imageformat.ImageFormat r3, boolean r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = com.facebook.imageformat.DefaultImageFormats.isHeifFormatAnimated(r3)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L12
            if (r4 == 0) goto L12
            X.0z9e r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L27
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L1a
            goto L24
        L12:
            X.0z9g r0 = r1.LIZ     // Catch: java.lang.Throwable -> L27
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L24
        L1a:
            android.util.SparseArray<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r1.LIZLLL     // Catch: java.lang.Throwable -> L27
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L24
            r0 = 0
            goto L25
        L24:
            r0 = 1
        L25:
            monitor-exit(r1)
            return r0
        L27:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1889280z9f.LJI(int, com.facebook.imageformat.ImageFormat, boolean):boolean");
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized void LIZIZ(int i, ImageFormat imageFormat, boolean z) {
        boolean z2;
        if (DefaultImageFormats.isHeifFormatAnimated(imageFormat) && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        CloseableReference.closeSafely(this.LJ);
        if (!z2) {
            if (C1889150z9S.isOptAnimCacheClear() && this.LJFF != -1) {
                for (int i2 = 0; i2 < i; i2++) {
                    this.LIZ.clear(i2);
                }
            } else {
                this.LIZ.clear(this.LJFF);
            }
        } else {
            this.LIZIZ.clear();
        }
        this.LJ = null;
        this.LJFF = -1;
        if (!C1889150z9S.isOptAnimCacheClear()) {
            for (int i3 = 0; i3 < this.LIZLLL.size(); i3++) {
                CloseableReference<CloseableImage> closeableReferenceValueAt = this.LIZLLL.valueAt(i3);
                if (closeableReferenceValueAt != null) {
                    CloseableReference.closeSafely(closeableReferenceValueAt);
                    if (!z2) {
                        this.LIZ.clear(this.LIZLLL.keyAt(i3));
                    }
                }
            }
        }
        this.LIZLLL.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010 A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:5:0x0007, B:15:0x0022, B:16:0x002c, B:18:0x0032, B:19:0x003d, B:20:0x0050, B:9:0x0010, B:14:0x001b), top: B:30:0x0007, outer: #1 }] */
    @Override // X.InterfaceC1890070zAw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(int r6, com.facebook.common.references.CloseableReference r7, com.facebook.imageformat.ImageFormat r8, boolean r9) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.facebook.common.internal.Preconditions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L6a
            r4 = 0
            if (r8 == 0) goto L10
            boolean r0 = com.facebook.imageformat.DefaultImageFormats.isHeifFormatAnimated(r8)     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L10
            if (r9 == 0) goto L10
            goto L22
        L10:
            com.facebook.common.references.CloseableReference r4 = LJIIIIZZ(r7)     // Catch: java.lang.Throwable -> L65
            if (r4 != 0) goto L1b
            com.facebook.common.references.CloseableReference.closeSafely(r4)     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r5)
            return
        L1b:
            X.0z9g r0 = r5.LIZ     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference r1 = r0.cache(r6, r4)     // Catch: java.lang.Throwable -> L65
            goto L2c
        L22:
            X.0z9e r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference r0 = r0.cache(r6, r7)     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference r1 = LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> L65
        L2c:
            boolean r0 = com.facebook.common.references.CloseableReference.isValid(r1)     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L50
            android.util.SparseArray<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference r0 = (com.facebook.common.references.CloseableReference) r0     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference.closeSafely(r0)     // Catch: java.lang.Throwable -> L65
        L3d:
            android.util.SparseArray<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L65
            r0.put(r6, r1)     // Catch: java.lang.Throwable -> L65
            java.lang.Class<?> r3 = X.C1889280z9f.LJI     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "cachePreparedFrame(%d) cached. Pending frames: %s"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L65
            android.util.SparseArray<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L65
            com.facebook.common.logging.FLog.v(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L65
            goto L60
        L50:
            com.facebook.common.references.CloseableReference r1 = r4.m680clone()     // Catch: java.lang.Throwable -> L65
            android.util.SparseArray<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r0 = r5.LIZLLL     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference r0 = (com.facebook.common.references.CloseableReference) r0     // Catch: java.lang.Throwable -> L65
            com.facebook.common.references.CloseableReference.closeSafely(r0)     // Catch: java.lang.Throwable -> L65
            goto L3d
        L60:
            com.facebook.common.references.CloseableReference.closeSafely(r4)     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r5)
            return
        L65:
            r0 = move-exception
            com.facebook.common.references.CloseableReference.closeSafely(r4)     // Catch: java.lang.Throwable -> L6a
            throw r0     // Catch: java.lang.Throwable -> L6a
        L6a:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1889280z9f.LIZ(int, com.facebook.common.references.CloseableReference, com.facebook.imageformat.ImageFormat, boolean):void");
    }

    @Override // X.InterfaceC1890070zAw
    public final synchronized void LIZJ(int i, CloseableReference closeableReference, ImageFormat imageFormat, boolean z) {
        Preconditions.checkNotNull(closeableReference);
        LJIIJJI(i);
        CloseableReference<CloseableImage> closeableReferenceLJIIIIZZ = null;
        try {
            CloseableReference.closeSafely(this.LJ);
            if (imageFormat == null || !DefaultImageFormats.isHeifFormatAnimated(imageFormat) || !z) {
                closeableReferenceLJIIIIZZ = LJIIIIZZ(closeableReference);
                if (closeableReferenceLJIIIIZZ != null) {
                    this.LJ = this.LIZ.cache(i, closeableReferenceLJIIIIZZ);
                }
            } else {
                this.LJ = LJIIIIZZ(this.LIZIZ.cache(i, closeableReference));
            }
            this.LJFF = i;
        } finally {
            CloseableReference.closeSafely(closeableReferenceLJIIIIZZ);
        }
    }
}
