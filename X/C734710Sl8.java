package X;

import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734710Sl8 {
    public StickerContainer LIZ;
    public C734720Sl9 LIZIZ;

    public final int LIZ() {
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            return (int) c734720Sl9.LIZLLL;
        }
        return 0;
    }

    public final int LIZIZ() {
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            return (int) c734720Sl9.LJI;
        }
        return 0;
    }

    public final int LIZJ() {
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            return (int) c734720Sl9.LIZJ;
        }
        return 0;
    }

    public final float LJ() {
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            float f = c734720Sl9.LIZ;
            float f2 = c734720Sl9.LIZJ;
            if (f != f2) {
                return (f - f2) / 2.0f;
            }
        }
        return 0.0f;
    }

    public final int LJFF() {
        Number numberValueOf;
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        Number numberValueOf2 = 0;
        if (c734720Sl9 != null) {
            numberValueOf = Float.valueOf(c734720Sl9.LJIILJJIL);
        } else {
            numberValueOf = numberValueOf2;
        }
        int iIntValue = numberValueOf.intValue();
        C734720Sl9 c734720Sl92 = this.LIZIZ;
        if (c734720Sl92 != null) {
            numberValueOf2 = Float.valueOf(c734720Sl92.LIZJ);
        }
        return (iIntValue - numberValueOf2.intValue()) / 2;
    }

    public C734710Sl8(StickerContainer stickerContainer) {
        Intrinsics.checkNotNullParameter(stickerContainer, "stickerContainer");
        this.LIZ = stickerContainer;
    }

    public final float LJII(float f) {
        float f2;
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            f2 = c734720Sl9.LJI;
        } else {
            f2 = 0.0f;
        }
        return f - f2;
    }

    public final float LJIIIZ(float f) {
        float f2;
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            f2 = c734720Sl9.LIZIZ;
        } else {
            f2 = 0.0f;
        }
        return f * f2;
    }

    public final float LJIIJJI(float f) {
        float f2;
        C734720Sl9 c734720Sl9 = this.LIZIZ;
        if (c734720Sl9 != null) {
            f2 = c734720Sl9.LIZ;
        } else {
            f2 = 0.0f;
        }
        return f * f2;
    }

    public final float LJIIIIZZ(float f) {
        C734720Sl9 c734720Sl9;
        C734720Sl9 c734720Sl92 = this.LIZIZ;
        Float fValueOf = null;
        if (c734720Sl92 != null) {
            fValueOf = Float.valueOf(c734720Sl92.LIZLLL);
        }
        float f2 = 0.0f;
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && (c734720Sl9 = this.LIZIZ) != null && Float.valueOf(c734720Sl9.LIZLLL) != null) {
            C734720Sl9 c734720Sl93 = this.LIZIZ;
            if (c734720Sl93 != null) {
                f2 = c734720Sl93.LIZLLL;
            }
            return f * f2;
        }
        throw new IllegalArgumentException("[CoordinateTransformer]canvasHeight is 0");
    }

    public final float LJIIJ(float f) {
        C734720Sl9 c734720Sl9;
        C734720Sl9 c734720Sl92 = this.LIZIZ;
        Float fValueOf = null;
        if (c734720Sl92 != null) {
            fValueOf = Float.valueOf(c734720Sl92.LIZJ);
        }
        float f2 = 0.0f;
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && (c734720Sl9 = this.LIZIZ) != null && Float.valueOf(c734720Sl9.LIZJ) != null) {
            C734720Sl9 c734720Sl93 = this.LIZIZ;
            if (c734720Sl93 != null) {
                f2 = c734720Sl93.LIZJ;
            }
            return f * f2;
        }
        throw new IllegalArgumentException("[CoordinateTransformer]canvasWidth is 0");
    }

    public final float LJIIL(float f) {
        C734720Sl9 c734720Sl9;
        C734720Sl9 c734720Sl92 = this.LIZIZ;
        Float fValueOf = null;
        if (c734720Sl92 != null) {
            fValueOf = Float.valueOf(c734720Sl92.LIZLLL);
        }
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && (c734720Sl9 = this.LIZIZ) != null && Float.valueOf(c734720Sl9.LIZLLL) != null) {
            C734720Sl9 c734720Sl93 = this.LIZIZ;
            if (c734720Sl93 != null) {
                float f2 = c734720Sl93.LIZLLL;
                if (f2 != 0.0f) {
                    return f / f2;
                }
            }
            throw new IllegalArgumentException("[CoordinateTransformer]canvasHeight is 0");
        }
        throw new IllegalArgumentException("[CoordinateTransformer]canvasHeight is 0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJIILIIL(float r5) {
        /*
            r4 = this;
            X.0Sl9 r0 = r4.LIZIZ
            r3 = 0
            if (r0 == 0) goto L39
            float r0 = r0.LIZIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        Lb:
            r2 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L32
            X.0Sl9 r0 = r4.LIZIZ
            if (r0 == 0) goto L1a
            float r0 = r0.LIZIZ
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 != 0) goto L32
            X.0Sl9 r0 = r4.LIZIZ
            if (r0 == 0) goto L3b
            float r1 = r0.LIZIZ
        L26:
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 != 0) goto L3b
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "[CoordinateTransformer#pixelHeightToNormalizedSurface]surfaceHeight is 0"
            r1.<init>(r0)
            throw r1
        L32:
            X.0Sl9 r0 = r4.LIZIZ
            if (r0 == 0) goto L3b
            float r1 = r0.LIZLLL
            goto L26
        L39:
            r0 = r3
            goto Lb
        L3b:
            float r5 = r5 / r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C734710Sl8.LJIILIIL(float):float");
    }

    public final float LJIILJJIL(float f) {
        C734720Sl9 c734720Sl9;
        C734720Sl9 c734720Sl92 = this.LIZIZ;
        Float fValueOf = null;
        if (c734720Sl92 != null) {
            fValueOf = Float.valueOf(c734720Sl92.LIZJ);
        }
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && (c734720Sl9 = this.LIZIZ) != null && Float.valueOf(c734720Sl9.LIZJ) != null) {
            C734720Sl9 c734720Sl93 = this.LIZIZ;
            if (c734720Sl93 != null) {
                float f2 = c734720Sl93.LIZJ;
                if (f2 != 0.0f) {
                    return f / f2;
                }
            }
            throw new IllegalArgumentException("[CoordinateTransformer]canvasWidth is 0");
        }
        throw new IllegalArgumentException("[CoordinateTransformer]canvasWidth is 0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJIILL(float r5) {
        /*
            r4 = this;
            X.0Sl9 r0 = r4.LIZIZ
            r3 = 0
            if (r0 == 0) goto L39
            float r0 = r0.LIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        Lb:
            r2 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L32
            X.0Sl9 r0 = r4.LIZIZ
            if (r0 == 0) goto L1a
            float r0 = r0.LIZ
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 != 0) goto L32
            X.0Sl9 r0 = r4.LIZIZ
            if (r0 == 0) goto L3b
            float r1 = r0.LIZ
        L26:
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 != 0) goto L3b
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "[CoordinateTransformer#pixelWidthToNormalizedSurface]surfaceWidth is 0"
            r1.<init>(r0)
            throw r1
        L32:
            X.0Sl9 r0 = r4.LIZIZ
            if (r0 == 0) goto L3b
            float r1 = r0.LIZJ
            goto L26
        L39:
            r0 = r3
            goto Lb
        L3b:
            float r5 = r5 / r1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C734710Sl8.LJIILL(float):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.RectF LIZLLL(com.ss.android.ugc.tools.sticker.manager.BaseSticker r14) {
        /*
            Method dump skipped, instructions count: 169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C734710Sl8.LIZLLL(com.ss.android.ugc.tools.sticker.manager.BaseSticker):android.graphics.RectF");
    }

    public final boolean LJI(BaseSticker sticker, float f, float f2) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return C733580SjJ.LIZ(f, f2, sticker.LJJJJLL(), LIZLLL(sticker));
    }
}
