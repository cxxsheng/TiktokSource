package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* renamed from: X.1A8U, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A8U {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int[] LIZLLL = new int[10];

    public final int LIZIZ() {
        if ((this.LIZ & 128) != 0) {
            return this.LIZLLL[7];
        }
        return LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
    }

    public final int LIZ(int i) {
        int i2;
        int i3 = 1 << i;
        if ((this.LIZJ & i3) != 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if ((i3 & this.LIZIZ) != 0) {
            return i2 | 1;
        }
        return i2;
    }

    public final void LIZJ(int i, int i2, int i3) {
        int[] iArr = this.LIZLLL;
        if (i >= iArr.length) {
            return;
        }
        int i4 = 1 << i;
        this.LIZ |= i4;
        if ((i2 & 1) != 0) {
            this.LIZIZ |= i4;
        } else {
            this.LIZIZ &= ~i4;
        }
        if ((i2 & 2) != 0) {
            this.LIZJ |= i4;
        } else {
            this.LIZJ &= ~i4;
        }
        iArr[i] = i3;
    }
}
