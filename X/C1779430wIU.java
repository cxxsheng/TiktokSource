package X;

import com.google.zxing.ResultPoint;
import java.util.Formatter;

/* renamed from: X.0wIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779430wIU {
    public final C1779520wId LIZ;
    public final C1779470wIY[] LIZIZ;
    public C1779480wIZ LIZJ;
    public final int LIZLLL;

    public final String toString() {
        C1779470wIY[] c1779470wIYArr = this.LIZIZ;
        C1779470wIY c1779470wIY = c1779470wIYArr[0];
        if (c1779470wIY == null) {
            c1779470wIY = c1779470wIYArr[this.LIZLLL + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < c1779470wIY.LIZIZ.length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.LIZLLL + 2; i2++) {
                    C1779470wIY c1779470wIY2 = this.LIZIZ[i2];
                    if (c1779470wIY2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C1779490wIa c1779490wIa = c1779470wIY2.LIZIZ[i];
                        if (c1779490wIa == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c1779490wIa.LJ), Integer.valueOf(c1779490wIa.LIZLLL));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    public final void LIZ(C1779470wIY c1779470wIY) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        if (c1779470wIY != null) {
            C1779440wIV c1779440wIV = (C1779440wIV) c1779470wIY;
            C1779520wId c1779520wId = this.LIZ;
            C1779490wIa[] c1779490wIaArr = c1779440wIV.LIZIZ;
            for (C1779490wIa c1779490wIa : c1779490wIaArr) {
                if (c1779490wIa != null) {
                    c1779490wIa.LJ = ((c1779490wIa.LIZLLL / 30) * 3) + (c1779490wIa.LIZJ / 3);
                }
            }
            c1779440wIV.LIZJ(c1779490wIaArr, c1779520wId);
            C1779480wIZ c1779480wIZ = c1779440wIV.LIZ;
            if (c1779440wIV.LIZJ) {
                resultPoint = c1779480wIZ.LIZIZ;
                resultPoint2 = c1779480wIZ.LIZJ;
            } else {
                resultPoint = c1779480wIZ.LIZLLL;
                resultPoint2 = c1779480wIZ.LJ;
            }
            int y = ((int) resultPoint2.getY()) - c1779440wIV.LIZ.LJII;
            int i = -1;
            int iMax = 1;
            int i2 = 0;
            for (int y2 = ((int) resultPoint.getY()) - c1779440wIV.LIZ.LJII; y2 < y; y2++) {
                C1779490wIa c1779490wIa2 = c1779490wIaArr[y2];
                if (c1779490wIa2 != null) {
                    int i3 = c1779490wIa2.LJ;
                    int i4 = i3 - i;
                    if (i4 == 0) {
                        i2++;
                    } else {
                        if (i4 == 1) {
                            iMax = Math.max(iMax, i2);
                            i = c1779490wIa2.LJ;
                        } else if (i4 >= 0 && i3 < c1779520wId.LJ && i4 <= y2) {
                            if (iMax > 2) {
                                i4 *= iMax - 2;
                            }
                            if (i4 < y2) {
                                boolean z = false;
                                int i5 = 1;
                                while (true) {
                                    if (i5 <= i4) {
                                        if (z) {
                                            break;
                                        }
                                        if (c1779490wIaArr[y2 - i5] != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        i5++;
                                    } else if (!z) {
                                        i = c1779490wIa2.LJ;
                                    }
                                }
                            }
                            c1779490wIaArr[y2] = null;
                        } else {
                            c1779490wIaArr[y2] = null;
                        }
                        i2 = 1;
                    }
                }
            }
        }
    }

    public C1779430wIU(C1779520wId c1779520wId, C1779480wIZ c1779480wIZ) {
        this.LIZ = c1779520wId;
        int i = c1779520wId.LIZ;
        this.LIZLLL = i;
        this.LIZJ = c1779480wIZ;
        this.LIZIZ = new C1779470wIY[i + 2];
    }
}
