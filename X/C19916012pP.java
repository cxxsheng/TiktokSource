package X;

import java.util.List;

/* renamed from: X.12pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19916012pP {
    public static final void LIZIZ(List list, C0F8Q c0f8q) {
        AbstractC19916112pQ abstractC19916112pQ;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int iLIZ = c0f8q.LIZ();
        c0f8q.rewind();
        c0f8q.LJI(iLIZ);
        if (list.isEmpty()) {
            abstractC19916112pQ = C19917212pb.LIZJ;
        } else {
            abstractC19916112pQ = (AbstractC19916112pQ) list.get(0);
        }
        int size = list.size();
        float f11 = 0.0f;
        int i = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        while (i < size) {
            AbstractC19916112pQ abstractC19916112pQ2 = (AbstractC19916112pQ) list.get(i);
            if (abstractC19916112pQ2 instanceof C19917212pb) {
                c0f8q.close();
                c0f8q.LIZIZ(f16, f17);
                f14 = f16;
                f9 = f16;
                f15 = f17;
                f8 = f17;
            } else if (abstractC19916112pQ2 instanceof C19915912pO) {
                C19915912pO c19915912pO = (C19915912pO) abstractC19916112pQ2;
                float f18 = c19915912pO.LIZJ;
                f14 += f18;
                float f19 = c19915912pO.LIZLLL;
                c0f8q.LJIILIIL(f18, f19);
                f8 = f15 + f19;
                f16 = f12;
                f9 = f14;
                f17 = f13;
                f15 = f8;
            } else {
                if (abstractC19916112pQ2 instanceof C19915112pG) {
                    C19915112pG c19915112pG = (C19915112pG) abstractC19916112pQ2;
                    f14 = c19915112pG.LIZJ;
                    f15 = c19915112pG.LIZLLL;
                    c0f8q.LIZIZ(f14, f15);
                    f9 = f14;
                    f8 = f15;
                } else {
                    if (abstractC19916112pQ2 instanceof C19915812pN) {
                        C19915812pN c19915812pN = (C19915812pN) abstractC19916112pQ2;
                        c0f8q.LJII(c19915812pN.LIZJ, c19915812pN.LIZLLL);
                        f14 += c19915812pN.LIZJ;
                        f10 = c19915812pN.LIZLLL;
                    } else if (abstractC19916112pQ2 instanceof C19915012pF) {
                        C19915012pF c19915012pF = (C19915012pF) abstractC19916112pQ2;
                        c0f8q.LJIILJJIL(c19915012pF.LIZJ, c19915012pF.LIZLLL);
                        f14 = c19915012pF.LIZJ;
                        f15 = c19915012pF.LIZLLL;
                        f9 = f16;
                        f8 = f17;
                    } else if (abstractC19916112pQ2 instanceof C19915212pH) {
                        C19915212pH c19915212pH = (C19915212pH) abstractC19916112pQ2;
                        c0f8q.LJII(c19915212pH.LIZJ, f11);
                        f14 += c19915212pH.LIZJ;
                        f9 = f16;
                        f8 = f17;
                    } else if (abstractC19916112pQ2 instanceof C19914912pE) {
                        C19914912pE c19914912pE = (C19914912pE) abstractC19916112pQ2;
                        c0f8q.LJIILJJIL(c19914912pE.LIZJ, f15);
                        f14 = c19914912pE.LIZJ;
                        f8 = f17;
                        f9 = f16;
                    } else if (abstractC19916112pQ2 instanceof C19915312pI) {
                        C19915312pI c19915312pI = (C19915312pI) abstractC19916112pQ2;
                        c0f8q.LJII(f11, c19915312pI.LIZJ);
                        f10 = c19915312pI.LIZJ;
                    } else if (abstractC19916112pQ2 instanceof C19915412pJ) {
                        C19915412pJ c19915412pJ = (C19915412pJ) abstractC19916112pQ2;
                        c0f8q.LJIILJJIL(f14, c19915412pJ.LIZJ);
                        f15 = c19915412pJ.LIZJ;
                        f8 = f17;
                        f9 = f16;
                    } else {
                        if (abstractC19916112pQ2 instanceof C19916612pV) {
                            C19916612pV c19916612pV = (C19916612pV) abstractC19916112pQ2;
                            c0f8q.LJIIIIZZ(c19916612pV.LIZJ, c19916612pV.LIZLLL, c19916612pV.LJ, c19916612pV.LJFF, c19916612pV.LJI, c19916612pV.LJII);
                            f12 = c19916612pV.LJ + f14;
                            f13 = c19916612pV.LJFF + f15;
                            f14 += c19916612pV.LJI;
                            f7 = c19916612pV.LJII;
                        } else {
                            if (abstractC19916112pQ2 instanceof C19916512pU) {
                                C19916512pU c19916512pU = (C19916512pU) abstractC19916112pQ2;
                                c0f8q.LJIIL(c19916512pU.LIZJ, c19916512pU.LIZLLL, c19916512pU.LJ, c19916512pU.LJFF, c19916512pU.LJI, c19916512pU.LJII);
                                f12 = c19916512pU.LJ;
                                f13 = c19916512pU.LJFF;
                                f14 = c19916512pU.LJI;
                                f15 = c19916512pU.LJII;
                            } else if (abstractC19916112pQ2 instanceof C19916812pX) {
                                if (abstractC19916112pQ.LIZ) {
                                    f5 = f14 - f12;
                                    f6 = f15 - f13;
                                } else {
                                    f5 = 0.0f;
                                    f6 = 0.0f;
                                }
                                C19916812pX c19916812pX = (C19916812pX) abstractC19916112pQ2;
                                c0f8q.LJIIIIZZ(f5, f6, c19916812pX.LIZJ, c19916812pX.LIZLLL, c19916812pX.LJ, c19916812pX.LJFF);
                                f12 = c19916812pX.LIZJ + f14;
                                f13 = c19916812pX.LIZLLL + f15;
                                f14 += c19916812pX.LJ;
                                f7 = c19916812pX.LJFF;
                            } else if (abstractC19916112pQ2 instanceof C19915612pL) {
                                if (abstractC19916112pQ.LIZ) {
                                    float f20 = 2;
                                    f14 = (f14 * f20) - f12;
                                    f4 = (f20 * f15) - f13;
                                } else {
                                    f4 = f15;
                                }
                                C19915612pL c19915612pL = (C19915612pL) abstractC19916112pQ2;
                                c0f8q.LJIIL(f14, f4, c19915612pL.LIZJ, c19915612pL.LIZLLL, c19915612pL.LJ, c19915612pL.LJFF);
                                f12 = c19915612pL.LIZJ;
                                f13 = c19915612pL.LIZLLL;
                                f14 = c19915612pL.LJ;
                                f15 = c19915612pL.LJFF;
                            } else {
                                if (abstractC19916112pQ2 instanceof C19916712pW) {
                                    C19916712pW c19916712pW = (C19916712pW) abstractC19916112pQ2;
                                    c0f8q.LJIIIZ(c19916712pW.LIZJ, c19916712pW.LIZLLL, c19916712pW.LJ, c19916712pW.LJFF);
                                    f12 = c19916712pW.LIZJ + f14;
                                    f13 = c19916712pW.LIZLLL + f15;
                                    f14 += c19916712pW.LJ;
                                    f3 = c19916712pW.LJFF;
                                } else if (abstractC19916112pQ2 instanceof C19915512pK) {
                                    C19915512pK c19915512pK = (C19915512pK) abstractC19916112pQ2;
                                    c0f8q.LJIIJ(c19915512pK.LIZJ, c19915512pK.LIZLLL, c19915512pK.LJ, c19915512pK.LJFF);
                                    f12 = c19915512pK.LIZJ;
                                    f13 = c19915512pK.LIZLLL;
                                    f14 = c19915512pK.LJ;
                                    f15 = c19915512pK.LJFF;
                                } else if (abstractC19916112pQ2 instanceof C19916912pY) {
                                    if (abstractC19916112pQ.LIZIZ) {
                                        f = f14 - f12;
                                        f2 = f15 - f13;
                                    } else {
                                        f = 0.0f;
                                        f2 = 0.0f;
                                    }
                                    C19916912pY c19916912pY = (C19916912pY) abstractC19916112pQ2;
                                    c0f8q.LJIIIZ(f, f2, c19916912pY.LIZJ, c19916912pY.LIZLLL);
                                    f12 = f + f14;
                                    f13 = f2 + f15;
                                    f14 += c19916912pY.LIZJ;
                                    f3 = c19916912pY.LIZLLL;
                                } else if (abstractC19916112pQ2 instanceof C19915712pM) {
                                    if (abstractC19916112pQ.LIZIZ) {
                                        float f21 = 2;
                                        f14 = (f14 * f21) - f12;
                                        f15 = (f21 * f15) - f13;
                                    }
                                    C19915712pM c19915712pM = (C19915712pM) abstractC19916112pQ2;
                                    c0f8q.LJIIJ(f14, f15, c19915712pM.LIZJ, c19915712pM.LIZLLL);
                                    f12 = f14;
                                    f13 = f15;
                                    f14 = c19915712pM.LIZJ;
                                    f15 = c19915712pM.LIZLLL;
                                } else if (abstractC19916112pQ2 instanceof C19916412pT) {
                                    C19916412pT c19916412pT = (C19916412pT) abstractC19916112pQ2;
                                    f12 = c19916412pT.LJII + f14;
                                    f13 = c19916412pT.LJIIIIZZ + f15;
                                    LIZ(c0f8q, f14, f15, f12, f13, c19916412pT.LIZJ, c19916412pT.LIZLLL, c19916412pT.LJ, c19916412pT.LJFF, c19916412pT.LJI);
                                    f14 = f12;
                                    f15 = f13;
                                } else if (abstractC19916112pQ2 instanceof C19916212pR) {
                                    C19916212pR c19916212pR = (C19916212pR) abstractC19916112pQ2;
                                    LIZ(c0f8q, f14, f15, c19916212pR.LJII, c19916212pR.LJIIIIZZ, c19916212pR.LIZJ, c19916212pR.LIZLLL, c19916212pR.LJ, c19916212pR.LJFF, c19916212pR.LJI);
                                    f14 = c19916212pR.LJII;
                                    f15 = c19916212pR.LJIIIIZZ;
                                    f12 = f14;
                                    f13 = f15;
                                }
                                f15 += f3;
                            }
                            i++;
                            f11 = 0.0f;
                            abstractC19916112pQ = abstractC19916112pQ2;
                        }
                        f15 += f7;
                        i++;
                        f11 = 0.0f;
                        abstractC19916112pQ = abstractC19916112pQ2;
                    }
                    f15 += f10;
                    f9 = f16;
                    f8 = f17;
                }
                f16 = f12;
                f17 = f13;
            }
            f13 = f17;
            f17 = f8;
            f12 = f16;
            f16 = f9;
            i++;
            f11 = 0.0f;
            abstractC19916112pQ = abstractC19916112pQ2;
        }
    }

    public static final void LIZ(C0F8Q c0f8q, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        boolean z3;
        double d10 = d2;
        double d11 = d;
        double d12 = (d7 / 180) * 3.141592653589793d;
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double d13 = ((d11 * dCos) + (d10 * dSin)) / d5;
        double d14 = (((-d11) * dSin) + (d10 * dCos)) / d6;
        double d15 = ((d3 * dCos) + (d4 * dSin)) / d5;
        double d16 = (((-d3) * dSin) + (d4 * dCos)) / d6;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = 2;
        double d20 = (d13 + d15) / d19;
        double d21 = (d14 + d16) / d19;
        double d22 = (d17 * d17) + (d18 * d18);
        if (d22 == 0.0d) {
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d22) / 1.99999d);
            LIZ(c0f8q, d11, d10, d3, d4, d5 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d23);
        double d24 = d17 * dSqrt2;
        double d25 = dSqrt2 * d18;
        if (z == z2) {
            d8 = d20 - d25;
            d9 = d21 + d24;
        } else {
            d8 = d20 + d25;
            d9 = d21 - d24;
        }
        double dAtan2 = Math.atan2(d14 - d9, d13 - d8);
        double dAtan22 = Math.atan2(d16 - d9, d15 - d8) - dAtan2;
        if (dAtan22 >= 0.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            if (dAtan22 > 0.0d) {
                dAtan22 -= 6.283185307179586d;
            } else {
                dAtan22 += 6.283185307179586d;
            }
        }
        double d26 = d8 * d5;
        double d27 = d9 * d6;
        double d28 = (d26 * dCos) - (d27 * dSin);
        double d29 = (d26 * dSin) + (d27 * dCos);
        double d30 = 4;
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * d30) / 3.141592653589793d));
        double dCos2 = Math.cos(d12);
        double dSin2 = Math.sin(d12);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d31 = -d5;
        double d32 = d31 * dCos2;
        double d33 = d6 * dSin2;
        double d34 = (d32 * dSin3) - (d33 * dCos3);
        double d35 = d31 * dSin2;
        double d36 = d6 * dCos2;
        double d37 = (dSin3 * d35) + (dCos3 * d36);
        double d38 = dAtan22 / iCeil;
        int i = 0;
        while (i < iCeil) {
            double d39 = dAtan2 + d38;
            double dSin4 = Math.sin(d39);
            double dCos4 = Math.cos(d39);
            double d40 = (d28 + ((d5 * dCos2) * dCos4)) - (d33 * dSin4);
            double d41 = d29 + (d5 * dSin2 * dCos4) + (d36 * dSin4);
            double d42 = (d32 * dSin4) - (d33 * dCos4);
            double d43 = (dSin4 * d35) + (dCos4 * d36);
            double d44 = d39 - dAtan2;
            double dTan = Math.tan(d44 / d19);
            double dSin5 = (Math.sin(d44) * (Math.sqrt(d30 + ((3.0d * dTan) * dTan)) - 1)) / 3;
            c0f8q.LJIIL((float) (d11 + (d34 * dSin5)), (float) (d10 + (d37 * dSin5)), (float) (d40 - (dSin5 * d42)), (float) (d41 - (dSin5 * d43)), (float) d40, (float) d41);
            i++;
            d11 = d40;
            dAtan2 = d39;
            d37 = d43;
            d34 = d42;
            d10 = d41;
        }
    }
}
