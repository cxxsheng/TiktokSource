package com.bytedance.android.live.core.gl.primitive;

import X.C1895360zJT;
import X.C1895370zJU;
import android.opengl.Matrix;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Transform {
    public final C1895370zJU LIZ = new C1895370zJU();
    public final C1895370zJU LIZIZ = new C1895370zJU();
    public final C1895370zJU LIZJ = new C1895370zJU(1.0f, 1.0f, 1.0f);
    public final RotationOrder LIZLLL = RotationOrder.XYZ;
    public final float[] LJ;
    public PositionAdapter LJFF;

    public final void LIZ() {
        Matrix.rotateM(this.LJ, 0, this.LIZIZ.LIZ, 1.0f, 0.0f, 0.0f);
    }

    public final void LIZIZ() {
        Matrix.rotateM(this.LJ, 0, this.LIZIZ.LIZIZ, 0.0f, 1.0f, 0.0f);
    }

    public final void LIZJ() {
        Matrix.rotateM(this.LJ, 0, this.LIZIZ.LIZJ, 0.0f, 0.0f, 1.0f);
    }

    public Transform() {
        float[] fArr = new float[16];
        this.LJ = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public final void setPositionAdapter(PositionAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LJFF = adapter;
    }

    public final void LIZLLL(Axis axis, float f) {
        Intrinsics.checkNotNullParameter(axis, "axis");
        int i = C1895360zJT.LIZ[axis.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1895370zJU c1895370zJU = this.LIZ;
                    c1895370zJU.LIZJ = f;
                    c1895370zJU.LIZLLL = true;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C1895370zJU c1895370zJU2 = this.LIZ;
            c1895370zJU2.LIZIZ = f;
            c1895370zJU2.LIZLLL = true;
            return;
        }
        C1895370zJU c1895370zJU3 = this.LIZ;
        c1895370zJU3.LIZ = f;
        c1895370zJU3.LIZLLL = true;
    }

    public final void setRotation(float f, float f2, float f3) {
        C1895370zJU c1895370zJU = this.LIZIZ;
        c1895370zJU.LIZ = f;
        c1895370zJU.LIZIZ = f2;
        c1895370zJU.LIZJ = f3;
        c1895370zJU.LIZLLL = true;
    }

    public final void setPosition(float f, float f2, float f3) {
        float[] fArrConvertPoint;
        PositionAdapter positionAdapter = this.LJFF;
        if (positionAdapter != null && (fArrConvertPoint = positionAdapter.convertPoint(new float[]{f, f2})) != null) {
            C1895370zJU c1895370zJU = this.LIZ;
            float f4 = fArrConvertPoint[0];
            float f5 = fArrConvertPoint[1];
            PositionAdapter positionAdapter2 = this.LJFF;
            if (positionAdapter2 != null) {
                f3 = positionAdapter2.convertWidth(f3);
            }
            c1895370zJU.LIZ = f4;
            c1895370zJU.LIZIZ = f5;
            c1895370zJU.LIZJ = f3;
            c1895370zJU.LIZLLL = true;
            return;
        }
        C1895370zJU c1895370zJU2 = this.LIZ;
        c1895370zJU2.LIZ = f;
        c1895370zJU2.LIZIZ = f2;
        c1895370zJU2.LIZJ = f3;
        c1895370zJU2.LIZLLL = true;
    }
}
