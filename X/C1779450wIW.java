package X;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: X.0wIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779450wIW {
    public static final C1779530wIe LIZ = new C1779530wIe();

    public static C1779480wIZ LIZ(C1779440wIV c1779440wIV) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        ResultPoint resultPoint4;
        int i;
        if (c1779440wIV == null) {
            return null;
        }
        C1779520wId c1779520wIdLIZIZ = c1779440wIV.LIZIZ();
        int i2 = 0;
        if (c1779520wIdLIZIZ == null) {
            return null;
        }
        C1779480wIZ c1779480wIZ = c1779440wIV.LIZ;
        if (c1779440wIV.LIZJ) {
            resultPoint = c1779480wIZ.LIZIZ;
            resultPoint2 = c1779480wIZ.LIZJ;
        } else {
            resultPoint = c1779480wIZ.LIZLLL;
            resultPoint2 = c1779480wIZ.LJ;
        }
        int y = ((int) resultPoint2.getY()) - c1779440wIV.LIZ.LJII;
        C1779490wIa[] c1779490wIaArr = c1779440wIV.LIZIZ;
        int i3 = -1;
        int iMax = 1;
        int i4 = 0;
        for (int y2 = ((int) resultPoint.getY()) - c1779440wIV.LIZ.LJII; y2 < y; y2++) {
            C1779490wIa c1779490wIa = c1779490wIaArr[y2];
            if (c1779490wIa != null) {
                int i5 = ((c1779490wIa.LIZLLL / 30) * 3) + (c1779490wIa.LIZJ / 3);
                c1779490wIa.LJ = i5;
                int i6 = i5 - i3;
                if (i6 == 0) {
                    i4++;
                } else if (i6 == 1) {
                    iMax = Math.max(iMax, i4);
                    i3 = c1779490wIa.LJ;
                    i4 = 1;
                } else if (i5 >= c1779520wIdLIZIZ.LJ) {
                    c1779490wIaArr[y2] = null;
                } else {
                    i4 = 1;
                    i3 = i5;
                }
            }
        }
        int i7 = c1779520wIdLIZIZ.LJ;
        int[] iArr = new int[i7];
        for (C1779490wIa c1779490wIa2 : c1779440wIV.LIZIZ) {
            if (c1779490wIa2 != null && (i = c1779490wIa2.LJ) < i7) {
                iArr[i] = iArr[i] + 1;
            }
        }
        int iMax2 = -1;
        for (int i8 : iArr) {
            iMax2 = Math.max(iMax2, i8);
        }
        int i9 = 0;
        for (int i10 : iArr) {
            i9 += iMax2 - i10;
            if (i10 > 0) {
                break;
            }
        }
        C1779490wIa[] c1779490wIaArr2 = c1779440wIV.LIZIZ;
        for (int i11 = 0; i9 > 0 && c1779490wIaArr2[i11] == null; i11++) {
            i9--;
        }
        int i12 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i13 = iArr[length];
            i12 += iMax2 - i13;
            if (i13 > 0) {
                break;
            }
        }
        for (int length2 = c1779490wIaArr2.length - 1; i12 > 0 && c1779490wIaArr2[length2] == null; length2--) {
            i12--;
        }
        C1779480wIZ c1779480wIZ2 = c1779440wIV.LIZ;
        boolean z = c1779440wIV.LIZJ;
        ResultPoint resultPoint5 = c1779480wIZ2.LIZIZ;
        ResultPoint resultPoint6 = c1779480wIZ2.LIZJ;
        ResultPoint resultPoint7 = c1779480wIZ2.LIZLLL;
        ResultPoint resultPoint8 = c1779480wIZ2.LJ;
        if (i9 > 0) {
            if (z) {
                resultPoint4 = resultPoint5;
            } else {
                resultPoint4 = resultPoint7;
            }
            int y3 = ((int) resultPoint4.getY()) - i9;
            if (y3 >= 0) {
                i2 = y3;
            }
            ResultPoint resultPoint9 = new ResultPoint(resultPoint4.getX(), i2);
            if (z) {
                resultPoint5 = resultPoint9;
            } else {
                resultPoint7 = resultPoint9;
            }
        }
        if (i12 > 0) {
            if (z) {
                resultPoint3 = c1779480wIZ2.LIZJ;
            } else {
                resultPoint3 = c1779480wIZ2.LJ;
            }
            int y4 = ((int) resultPoint3.getY()) + i12;
            if (y4 >= c1779480wIZ2.LIZ.getHeight()) {
                y4 = c1779480wIZ2.LIZ.getHeight() - 1;
            }
            ResultPoint resultPoint10 = new ResultPoint(resultPoint3.getX(), y4);
            if (z) {
                resultPoint6 = resultPoint10;
            } else {
                resultPoint8 = resultPoint10;
            }
        }
        return new C1779480wIZ(c1779480wIZ2.LIZ, resultPoint5, resultPoint6, resultPoint7, resultPoint8);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:281)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:170:0x03bd. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:272:0x037a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0363 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1779220wI9 LIZIZ(int r17, int[] r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 1214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1779450wIW.LIZIZ(int, int[], int[]):X.0wI9");
    }

    public static C1779440wIV LIZLLL(BitMatrix bitMatrix, C1779480wIZ c1779480wIZ, ResultPoint resultPoint, boolean z, int i, int i2) {
        C1779440wIV c1779440wIV = new C1779440wIV(c1779480wIZ, z);
        int i3 = 0;
        while (true) {
            int i4 = 1;
            while (true) {
                int x = (int) resultPoint.getX();
                for (int y = (int) resultPoint.getY(); y <= c1779480wIZ.LJIIIIZZ && y >= c1779480wIZ.LJII; y += i4) {
                    C1779490wIa c1779490wIaLIZJ = LIZJ(bitMatrix, 0, bitMatrix.getWidth(), z, x, y, i, i2);
                    if (c1779490wIaLIZJ != null) {
                        c1779440wIV.LIZIZ[y - c1779440wIV.LIZ.LJII] = c1779490wIaLIZJ;
                        if (z) {
                            x = c1779490wIaLIZJ.LIZ;
                        } else {
                            x = c1779490wIaLIZJ.LIZIZ;
                        }
                    }
                }
                i3++;
                if (i3 < 2) {
                    if (i3 != 0) {
                        i4 = -1;
                    }
                } else {
                    return c1779440wIV;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0059, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0059, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0059, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1779490wIa LIZJ(com.google.zxing.common.BitMatrix r16, int r17, int r18, boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1779450wIW.LIZJ(com.google.zxing.common.BitMatrix, int, int, boolean, int, int, int, int):X.0wIa");
    }
}
