package X;

/* renamed from: X.0wIV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779440wIV extends C1779470wIY {
    public final boolean LIZJ;

    @Override // X.C1779470wIY
    public final String toString() {
        return "IsLeft: " + this.LIZJ + '\n' + super.toString();
    }

    public final C1779520wId LIZIZ() {
        C1779490wIa[] c1779490wIaArr = this.LIZIZ;
        C841303Ai c841303Ai = new C841303Ai();
        C841303Ai c841303Ai2 = new C841303Ai();
        C841303Ai c841303Ai3 = new C841303Ai();
        C841303Ai c841303Ai4 = new C841303Ai();
        for (C1779490wIa c1779490wIa : c1779490wIaArr) {
            if (c1779490wIa != null) {
                int i = c1779490wIa.LIZLLL;
                int i2 = ((i / 30) * 3) + (c1779490wIa.LIZJ / 3);
                c1779490wIa.LJ = i2;
                int i3 = i % 30;
                if (!this.LIZJ) {
                    i2 += 2;
                }
                int i4 = i2 % 3;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            c841303Ai.LIZIZ(i3 + 1);
                        }
                    } else {
                        c841303Ai4.LIZIZ(i3 / 3);
                        c841303Ai3.LIZIZ(i3 % 3);
                    }
                } else {
                    c841303Ai2.LIZIZ((i3 * 3) + 1);
                }
            }
        }
        if (c841303Ai.LIZ().length != 0 && c841303Ai2.LIZ().length != 0 && c841303Ai3.LIZ().length != 0 && c841303Ai4.LIZ().length != 0 && c841303Ai.LIZ()[0] > 0 && c841303Ai2.LIZ()[0] + c841303Ai3.LIZ()[0] >= 3 && c841303Ai2.LIZ()[0] + c841303Ai3.LIZ()[0] <= 90) {
            C1779520wId c1779520wId = new C1779520wId(c841303Ai.LIZ()[0], c841303Ai2.LIZ()[0], c841303Ai3.LIZ()[0], c841303Ai4.LIZ()[0]);
            LIZJ(c1779490wIaArr, c1779520wId);
            return c1779520wId;
        }
        return null;
    }

    public C1779440wIV(C1779480wIZ c1779480wIZ, boolean z) {
        super(c1779480wIZ);
        this.LIZJ = z;
    }

    public final void LIZJ(C1779490wIa[] c1779490wIaArr, C1779520wId c1779520wId) {
        for (int i = 0; i < c1779490wIaArr.length; i++) {
            C1779490wIa c1779490wIa = c1779490wIaArr[i];
            if (c1779490wIa != null) {
                int i2 = c1779490wIa.LIZLLL % 30;
                int i3 = c1779490wIa.LJ;
                if (i3 > c1779520wId.LJ) {
                    c1779490wIaArr[i] = null;
                } else {
                    if (!this.LIZJ) {
                        i3 += 2;
                    }
                    int i4 = i3 % 3;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2 && i2 + 1 != c1779520wId.LIZ) {
                                c1779490wIaArr[i] = null;
                            }
                        } else if (i2 / 3 != c1779520wId.LIZIZ || i2 % 3 != c1779520wId.LIZLLL) {
                            c1779490wIaArr[i] = null;
                        }
                    } else if ((i2 * 3) + 1 != c1779520wId.LIZJ) {
                        c1779490wIaArr[i] = null;
                    }
                }
            }
        }
    }
}
