package X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EYL implements InterfaceC369450ETs {
    public final PathMeasure LIZ;
    public final float[] LIZIZ;
    public final float[] LIZJ;

    @Override // X.InterfaceC369450ETs
    public final boolean LIZJ() {
        return this.LIZ.nextContour();
    }

    @Override // X.InterfaceC369020ESb
    public final float getLength() {
        return this.LIZ.getLength();
    }

    public C0EYL(PathMeasure internalPathMeasure) {
        Intrinsics.checkNotNullParameter(internalPathMeasure, "internalPathMeasure");
        this.LIZ = internalPathMeasure;
        this.LIZIZ = new float[2];
        this.LIZJ = new float[2];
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
        if (this.LIZ.getPosTan(f, this.LIZIZ, this.LIZJ)) {
            float[] fArr = this.LIZIZ;
            return C0EX3.LIZ(fArr[0], fArr[1]);
        }
        return C0EYM.LIZLLL;
    }

    @Override // X.InterfaceC369020ESb
    public final long LJ(float f) {
        if (this.LIZ.getPosTan(f, this.LIZIZ, this.LIZJ)) {
            float[] fArr = this.LIZJ;
            return C0EX3.LIZ(fArr[0], fArr[1]);
        }
        return C0EYM.LIZLLL;
    }

    @Override // X.InterfaceC369020ESb
    public final boolean LIZ(float f, float f2, C0F8Q destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        PathMeasure pathMeasure = this.LIZ;
        if (destination instanceof C0FJY) {
            return pathMeasure.getSegment(f, f2, ((C0FJY) destination).LIZIZ, true);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
