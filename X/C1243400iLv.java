package X;

/* renamed from: X.0iLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1243400iLv {
    public int LIZ;

    public void LIZ(boolean z) {
    }

    public void LIZJ(boolean z) {
    }

    public void LIZLLL(boolean z) {
    }

    public void LIZIZ(int i) {
        boolean z;
        boolean z2;
        int i2 = this.LIZ ^ i;
        boolean z3 = true;
        if ((i2 & 2) > 0) {
            if ((i & 2) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            LIZJ(z2);
        }
        if ((i2 & 8) > 0) {
            if ((i & 8) > 0) {
                z = true;
            } else {
                z = false;
            }
            LIZLLL(z);
        }
        if ((i2 & 4) > 0) {
            if ((i & 4) <= 0) {
                z3 = false;
            }
            LIZ(z3);
        }
        this.LIZ = i;
    }
}
