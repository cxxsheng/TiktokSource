package X;

import com.adobe.xmp.XMPException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Hsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375921Hsp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C2375881Hsl c2375881Hsl) {
        C2375881Hsl c2375881Hsl2 = c2375881Hsl.c;
        if (c2375881Hsl.LJIIIZ().LIZLLL(32)) {
            c2375881Hsl2.LJIILLIIL(c2375881Hsl);
        } else {
            c2375881Hsl2.LJII().remove(c2375881Hsl);
            if (((ArrayList) c2375881Hsl2.d).isEmpty()) {
                c2375881Hsl2.d = null;
            }
        }
        if (!c2375881Hsl2.LJIIL() && c2375881Hsl2.LJIIIZ().LJIIJJI()) {
            C2375881Hsl c2375881Hsl3 = c2375881Hsl2.c;
            c2375881Hsl3.LJII().remove(c2375881Hsl2);
            if (((ArrayList) c2375881Hsl3.d).isEmpty()) {
                c2375881Hsl3.d = null;
            }
        }
    }

    public static void LJII(C2375881Hsl c2375881Hsl) {
        if (!c2375881Hsl.LJIIIZ().LJIIIZ()) {
            return;
        }
        for (int i = 2; i <= c2375881Hsl.LJIIIIZZ(); i++) {
            C2375881Hsl c2375881HslLJI = c2375881Hsl.LJI(i);
            if (c2375881HslLJI.LJIILIIL() && "x-default".equals(c2375881HslLJI.LJIIJJI(1).b)) {
                try {
                    c2375881Hsl.LJII().remove(i - 1);
                    if (((ArrayList) c2375881Hsl.d).isEmpty()) {
                        c2375881Hsl.d = null;
                    }
                    c2375881Hsl.LIZIZ(1, c2375881HslLJI);
                } catch (XMPException unused) {
                }
                if (i == 2) {
                    c2375881Hsl.LJI(2).b = c2375881HslLJI.b;
                    return;
                }
                return;
            }
        }
    }

    public static int LJI(C2375881Hsl c2375881Hsl, String str) {
        if (c2375881Hsl.LJIIIZ().LJIIIIZZ()) {
            for (int i = 1; i <= c2375881Hsl.LJIIIIZZ(); i++) {
                C2375881Hsl c2375881HslLJI = c2375881Hsl.LJI(i);
                if (c2375881HslLJI.LJIILIIL() && "xml:lang".equals(c2375881HslLJI.LJIIJJI(1).a) && str.equals(c2375881HslLJI.LJIIJJI(1).b)) {
                    return i;
                }
            }
            return -1;
        }
        throw new XMPException("Language item must be used on array", 102);
    }

    public static C2375991Hsw LJIIIIZZ(C2375991Hsw c2375991Hsw, Object obj) {
        if (c2375991Hsw == null) {
            c2375991Hsw = new C2375991Hsw();
        }
        if (c2375991Hsw.LJIIIZ()) {
            c2375991Hsw.LJI(2048, true);
        }
        if (c2375991Hsw.LIZLLL(2048)) {
            c2375991Hsw.LJI(1024, true);
        }
        if (c2375991Hsw.LIZLLL(1024)) {
            c2375991Hsw.LJI(512, true);
        }
        if (c2375991Hsw.LJIIJ() && obj != null && obj.toString().length() > 0) {
            throw new XMPException("Structs and arrays can't have values", 103);
        }
        c2375991Hsw.LIZ(c2375991Hsw.LIZ);
        return c2375991Hsw;
    }

    public static void LIZ(C2375881Hsl c2375881Hsl, String str, String str2) {
        C2375881Hsl c2375881Hsl2 = new C2375881Hsl("[]", str2, null);
        C2375881Hsl c2375881Hsl3 = new C2375881Hsl("xml:lang", str, null);
        c2375881Hsl2.LIZLLL(c2375881Hsl3);
        if (!"x-default".equals(c2375881Hsl3.b)) {
            c2375881Hsl.LIZJ(c2375881Hsl2);
        } else {
            c2375881Hsl.LIZIZ(1, c2375881Hsl2);
        }
    }

    public static C2375881Hsl LIZJ(C2375881Hsl c2375881Hsl, String str, boolean z) {
        if (!c2375881Hsl.LJIIIZ().LJIIJJI() && !c2375881Hsl.LJIIIZ().LIZLLL(256)) {
            if (c2375881Hsl.g) {
                if (!c2375881Hsl.LJIIIZ().LJIIIIZZ()) {
                    if (z) {
                        c2375881Hsl.LJIIIZ().LJIIL(true);
                    }
                } else {
                    throw new XMPException("Named children not allowed for arrays", 102);
                }
            } else {
                throw new XMPException("Named children only allowed for schemas and structs", 102);
            }
        }
        C2375881Hsl c2375881HslLJFF = C2375881Hsl.LJFF(str, c2375881Hsl.LJII());
        if (c2375881HslLJFF == null && z) {
            C2375881Hsl c2375881Hsl2 = new C2375881Hsl(str, null, new C2375991Hsw());
            c2375881Hsl2.g = true;
            c2375881Hsl.LIZJ(c2375881Hsl2);
            return c2375881Hsl2;
        }
        return c2375881HslLJFF;
    }

    public static C2375881Hsl LJFF(C2375881Hsl c2375881Hsl, C2376041Ht1 c2376041Ht1, boolean z) throws XMPException, NumberFormatException {
        int iLJI;
        int i = c2376041Ht1.LIZIZ;
        if (i == 1) {
            return LIZJ(c2375881Hsl, c2376041Ht1.LIZ, z);
        }
        if (i == 2) {
            String strSubstring = c2376041Ht1.LIZ.substring(1);
            C2375881Hsl c2375881HslLJFF = C2375881Hsl.LJFF(strSubstring, c2375881Hsl.e);
            if (c2375881HslLJFF != null || !z) {
                return c2375881HslLJFF;
            }
            C2375881Hsl c2375881Hsl2 = new C2375881Hsl(strSubstring, null, null);
            c2375881Hsl2.g = true;
            c2375881Hsl.LIZLLL(c2375881Hsl2);
            return c2375881Hsl2;
        }
        if (c2375881Hsl.LJIIIZ().LJIIIIZZ()) {
            if (i == 3) {
                String str = c2376041Ht1.LIZ;
                try {
                    iLJI = Integer.parseInt(str.substring(1, str.length() - 1));
                    if (iLJI >= 1) {
                        if (z && iLJI == c2375881Hsl.LJIIIIZZ() + 1) {
                            C2375881Hsl c2375881Hsl3 = new C2375881Hsl("[]", null, null);
                            c2375881Hsl3.g = true;
                            c2375881Hsl.LIZJ(c2375881Hsl3);
                        }
                    } else {
                        throw new XMPException("Array index must be larger than zero", 102);
                    }
                } catch (NumberFormatException unused) {
                    throw new XMPException("Array index not digits.", 102);
                }
            } else {
                if (i == 4) {
                    iLJI = c2375881Hsl.LJIIIIZZ();
                } else {
                    iLJI = -1;
                    if (i == 6) {
                        String[] strArrLJFF = C2372591HnS.LJFF(c2376041Ht1.LIZ);
                        String str2 = strArrLJFF[0];
                        String str3 = strArrLJFF[1];
                        for (int i2 = 1; i2 <= c2375881Hsl.LJIIIIZZ() && iLJI < 0; i2++) {
                            C2375881Hsl c2375881HslLJI = c2375881Hsl.LJI(i2);
                            if (c2375881HslLJI.LJIIIZ().LIZLLL(256)) {
                                int i3 = 1;
                                while (true) {
                                    if (i3 <= c2375881HslLJI.LJIIIIZZ()) {
                                        C2375881Hsl c2375881HslLJI2 = c2375881HslLJI.LJI(i3);
                                        if (str2.equals(c2375881HslLJI2.a) && str3.equals(c2375881HslLJI2.b)) {
                                            iLJI = i2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else {
                                throw new XMPException("Field selector must be used on array of struct", 102);
                            }
                        }
                    } else {
                        if (i == 5) {
                            String[] strArrLJFF2 = C2372591HnS.LJFF(c2376041Ht1.LIZ);
                            String str4 = strArrLJFF2[0];
                            String str5 = strArrLJFF2[1];
                            int i4 = c2376041Ht1.LIZLLL;
                            if ("xml:lang".equals(str4)) {
                                iLJI = LJI(c2375881Hsl, C2372591HnS.LJ(str5));
                                if (iLJI < 0) {
                                    if ((i4 & 4096) > 0) {
                                        C2375881Hsl c2375881Hsl4 = new C2375881Hsl("[]", null, null);
                                        c2375881Hsl4.LIZLLL(new C2375881Hsl("xml:lang", "x-default", null));
                                        c2375881Hsl.LIZIZ(1, c2375881Hsl4);
                                        iLJI = 1;
                                    }
                                }
                            } else {
                                iLJI = 1;
                                while (iLJI < c2375881Hsl.LJIIIIZZ()) {
                                    Iterator itLJIILL = c2375881Hsl.LJI(iLJI).LJIILL();
                                    while (itLJIILL.hasNext()) {
                                        C2375881Hsl c2375881Hsl5 = (C2375881Hsl) itLJIILL.next();
                                        if (!str4.equals(c2375881Hsl5.a) || !str5.equals(c2375881Hsl5.b)) {
                                        }
                                    }
                                    iLJI++;
                                }
                            }
                            return null;
                        }
                        throw new XMPException("Unknown array indexing step in FollowXPathStep", 9);
                    }
                }
                if (1 <= iLJI) {
                }
                return null;
            }
            if (iLJI <= c2375881Hsl.LJIIIIZZ()) {
                return c2375881Hsl.LJI(iLJI);
            }
            return null;
        }
        throw new XMPException("Indexing applied to non-array", 102);
    }

    public static C2375881Hsl LJ(C2375881Hsl c2375881Hsl, String str, String str2, boolean z) {
        C2375881Hsl c2375881HslLJFF = C2375881Hsl.LJFF(str, c2375881Hsl.LJII());
        if (c2375881HslLJFF == null && z) {
            C2375991Hsw c2375991Hsw = new C2375991Hsw();
            c2375991Hsw.LJI(Integer.MIN_VALUE, true);
            c2375881HslLJFF = new C2375881Hsl(str, null, c2375991Hsw);
            c2375881HslLJFF.g = true;
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            String strLIZ = c2375931Hsq.LIZ(str);
            if (strLIZ == null) {
                if (str2 != null && str2.length() != 0) {
                    strLIZ = c2375931Hsq.LIZLLL(str, str2);
                } else {
                    throw new XMPException("Unregistered schema namespace URI", 101);
                }
            }
            c2375881HslLJFF.b = strLIZ;
            c2375881Hsl.LIZJ(c2375881HslLJFF);
        }
        return c2375881HslLJFF;
    }

    public static C2375881Hsl LIZLLL(C2375881Hsl c2375881Hsl, C2375851Hsi c2375851Hsi, boolean z, C2375991Hsw c2375991Hsw) {
        C2375881Hsl c2375881Hsl2;
        if (c2375851Hsi.LIZJ() != 0) {
            C2375881Hsl c2375881HslLJ = LJ(c2375881Hsl, c2375851Hsi.LIZIZ(0).LIZ, null, z);
            if (c2375881HslLJ == null) {
                return null;
            }
            if (c2375881HslLJ.g) {
                c2375881HslLJ.g = false;
                c2375881Hsl2 = c2375881HslLJ;
            } else {
                c2375881Hsl2 = null;
            }
            for (int i = 1; i < c2375851Hsi.LIZJ(); i++) {
                try {
                    c2375881HslLJ = LJFF(c2375881HslLJ, c2375851Hsi.LIZIZ(i), z);
                    if (c2375881HslLJ != null) {
                        if (c2375881HslLJ.g) {
                            c2375881HslLJ.g = false;
                            if (i == 1 && c2375851Hsi.LIZIZ(i).LIZJ && c2375851Hsi.LIZIZ(i).LIZLLL != 0) {
                                c2375881HslLJ.LJIIIZ().LJI(c2375851Hsi.LIZIZ(i).LIZLLL, true);
                            } else if (i < c2375851Hsi.LIZJ() - 1 && c2375851Hsi.LIZIZ(i).LIZIZ == 1 && !c2375881HslLJ.LJIIIZ().LJIIJ()) {
                                c2375881HslLJ.LJIIIZ().LJIIL(true);
                            }
                            if (c2375881Hsl2 == null) {
                                c2375881Hsl2 = c2375881HslLJ;
                            }
                        }
                    } else {
                        if (z) {
                            LIZIZ(c2375881Hsl2);
                        }
                        return null;
                    }
                } catch (XMPException e) {
                    if (c2375881Hsl2 != null) {
                        LIZIZ(c2375881Hsl2);
                    }
                    throw e;
                }
            }
            if (c2375881Hsl2 != null) {
                C2375991Hsw c2375991HswLJIIIZ = c2375881HslLJ.LJIIIZ();
                if (c2375991Hsw != null) {
                    int i2 = c2375991HswLJIIIZ.LIZ | c2375991Hsw.LIZ;
                    c2375991HswLJIIIZ.LIZIZ(i2);
                    c2375991HswLJIIIZ.LIZ = i2;
                } else {
                    c2375991HswLJIIIZ.getClass();
                }
                c2375881HslLJ.f = c2375881HslLJ.LJIIIZ();
            }
            return c2375881HslLJ;
        }
        throw new XMPException("Empty XMPPath", 102);
    }
}
