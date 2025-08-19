package androidx.compose.ui.input.pointer.util;

import X.C371580Ean;
import X.C371600Eap;
import X.C806202yf;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes54.dex */
public final class VelocityTracker1D {
    public final boolean LIZ;
    public final Strategy LIZIZ;
    public final int LIZJ;
    public final C806202yf[] LIZLLL;
    public int LJ;
    public final float[] LJFF;
    public final float[] LJI;
    public final float[] LJII;

    public enum Strategy {
        Lsq2,
        Impulse
    }

    public VelocityTracker1D() {
        Strategy strategy = Strategy.Lsq2;
        this.LIZ = false;
        this.LIZIZ = strategy;
        int i = C371600Eap.LIZ[strategy.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                i2 = 3;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.LIZJ = i2;
        this.LIZLLL = new C806202yf[20];
        this.LJFF = new float[20];
        this.LJI = new float[20];
        this.LJII = new float[3];
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZIZ(float r14) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.util.VelocityTracker1D.LIZIZ(float):float");
    }

    public final void LIZ(float f, long j) {
        int i = (this.LJ + 1) % 20;
        this.LJ = i;
        C806202yf[] c806202yfArr = this.LIZLLL;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = C371580Ean.LIZ;
        C806202yf c806202yf = c806202yfArr[i];
        if (c806202yf == null) {
            c806202yfArr[i] = new C806202yf(j, f);
        } else {
            c806202yf.LIZ = j;
            c806202yf.LIZIZ = f;
        }
    }
}
