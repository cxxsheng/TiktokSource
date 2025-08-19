package X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EYK implements InterfaceC369020ESb {
    public final PathMeasure LIZ;
    public float[] LIZIZ;
    public float[] LIZJ;

    @Override // X.InterfaceC369020ESb
    public final float getLength() {
        return this.LIZ.getLength();
    }

    public C0EYK(PathMeasure pathMeasure) {
        this.LIZ = pathMeasure;
    }

    @Override // X.InterfaceC369020ESb
    public final void LIZIZ(C0F8Q c0f8q) {
        Path path;
        PathMeasure pathMeasure = this.LIZ;
        if (c0f8q != null) {
            if (c0f8q instanceof C0FJY) {
                path = ((C0FJY) c0f8q).LIZIZ;
            } else {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
        } else {
            path = null;
        }
        pathMeasure.setPath(path, false);
    }

    @Override // X.InterfaceC369020ESb
    public final long LIZLLL(float f) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new float[2];
        }
        if (this.LIZJ == null) {
            this.LIZJ = new float[2];
        }
        if (this.LIZ.getPosTan(f, this.LIZIZ, this.LIZJ)) {
            float[] fArr = this.LIZIZ;
            Intrinsics.checkNotNull(fArr);
            float f2 = fArr[0];
            float[] fArr2 = this.LIZIZ;
            Intrinsics.checkNotNull(fArr2);
            return C0EX3.LIZ(f2, fArr2[1]);
        }
        int i = C0EYM.LJ;
        return C0EYM.LIZLLL;
    }

    @Override // X.InterfaceC369020ESb
    public final long LJ(float f) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new float[2];
        }
        if (this.LIZJ == null) {
            this.LIZJ = new float[2];
        }
        if (this.LIZ.getPosTan(f, this.LIZIZ, this.LIZJ)) {
            float[] fArr = this.LIZJ;
            Intrinsics.checkNotNull(fArr);
            float f2 = fArr[0];
            float[] fArr2 = this.LIZJ;
            Intrinsics.checkNotNull(fArr2);
            return C0EX3.LIZ(f2, fArr2[1]);
        }
        return C0EYM.LIZLLL;
    }

    @Override // X.InterfaceC369020ESb
    public final boolean LIZ(float f, float f2, C0F8Q c0f8q) {
        PathMeasure pathMeasure = this.LIZ;
        if (c0f8q instanceof C0FJY) {
            return pathMeasure.getSegment(f, f2, ((C0FJY) c0f8q).LIZIZ, true);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
