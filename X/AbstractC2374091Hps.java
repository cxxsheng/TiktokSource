package X;

import java.util.BitSet;

/* renamed from: X.1Hps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2374091Hps {
    public static boolean LJIIZILJ(int i) {
        return i == (i & 255);
    }

    public static boolean LJIJ(int i) {
        return i == (i & 15);
    }

    public static boolean LJIJI(int i) {
        return i == (65535 & i);
    }

    public boolean LIZIZ(C2373521Hox c2373521Hox) {
        return this instanceof C2374381HqL;
    }

    public abstract int LIZLLL();

    public abstract String LJII(AbstractC2373351Hog abstractC2373351Hog);

    public abstract String LJIIIIZZ(AbstractC2373351Hog abstractC2373351Hog);

    public abstract boolean LJIIIZ(AbstractC2373351Hog abstractC2373351Hog);

    public abstract void LJIJJLI(C2373391Hok c2373391Hok, AbstractC2373351Hog abstractC2373351Hog);

    public BitSet LJI(AbstractC2373351Hog abstractC2373351Hog) {
        return new BitSet();
    }

    public static String LIZJ(AbstractC2373351Hog abstractC2373351Hog) {
        int iLJ = ((C2373521Hox) abstractC2373351Hog).LJ.LJ();
        if (iLJ == ((char) iLJ)) {
            return C2374501HqX.LIZJ(iLJ);
        }
        return C2374501HqX.LJ(iLJ);
    }

    public static String LIZ(AbstractC2373351Hog abstractC2373351Hog) {
        int iLJIILIIL = ((C2373521Hox) abstractC2373351Hog).LJIILIIL();
        if (iLJIILIIL == ((short) iLJIILIIL)) {
            char[] cArr = new char[5];
            if (iLJIILIIL < 0) {
                cArr[0] = '-';
                iLJIILIIL = -iLJIILIIL;
            } else {
                cArr[0] = '+';
            }
            for (int i = 0; i < 4; i++) {
                cArr[4 - i] = Character.forDigit(iLJIILIIL & 15, 16);
                iLJIILIIL >>= 4;
            }
            return new String(cArr);
        }
        return C2374501HqX.LIZ(iLJIILIIL);
    }

    public static boolean LJIIJ(C2373401Hol c2373401Hol) {
        int length = c2373401Hol.b.length;
        if (length < 2) {
            return true;
        }
        int iLIZJ = c2373401Hol.LJI(0).a;
        int i = 0;
        do {
            C2372881Hnv c2372881HnvLJI = c2373401Hol.LJI(i);
            if (c2372881HnvLJI.a != iLIZJ) {
                return false;
            }
            iLIZJ += c2372881HnvLJI.LIZJ();
            i++;
        } while (i < length);
        return true;
    }

    public static String LJIIL(AbstractC2374621Hqj abstractC2374621Hqj) {
        StringBuilder sb = new StringBuilder(100);
        sb.append('#');
        if (abstractC2374621Hqj instanceof C2374611Hqi) {
            sb.append("null");
        } else {
            sb.append(abstractC2374621Hqj.LJ());
            sb.append(' ');
            sb.append(abstractC2374621Hqj.toHuman());
        }
        return sb.toString();
    }

    public static String LJIILL(C2373401Hol c2373401Hol) {
        int length = c2373401Hol.b.length;
        StringBuilder sb = new StringBuilder((length * 5) + 2);
        sb.append('{');
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(c2373401Hol.LJI(i).LJFF());
        }
        sb.append('}');
        return sb.toString();
    }

    public static String LJIILLIIL(C2373401Hol c2373401Hol) {
        int length = c2373401Hol.b.length;
        StringBuilder sb = new StringBuilder(30);
        sb.append("{");
        if (length != 0) {
            if (length != 1) {
                C2372881Hnv c2372881HnvLJI = c2373401Hol.LJI(length - 1);
                if (c2372881HnvLJI.LIZJ() == 2) {
                    c2372881HnvLJI = c2372881HnvLJI.LJII(c2372881HnvLJI.a + 1);
                }
                sb.append(c2373401Hol.LJI(0).LJFF());
                sb.append("..");
                sb.append(c2372881HnvLJI.LJFF());
            } else {
                sb.append(c2373401Hol.LJI(0).LJFF());
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public static short LJ(int i, int i2) {
        if ((i & 255) == i) {
            if ((i2 & 255) == i2) {
                return (short) (i | (i2 << 8));
            }
            throw new IllegalArgumentException("high out of range 0..255");
        }
        throw new IllegalArgumentException("low out of range 0..255");
    }

    public static int LJIILIIL(int i, int i2) {
        if ((i & 15) == i) {
            if ((i2 & 15) == i2) {
                return i | (i2 << 4);
            }
            throw new IllegalArgumentException("high out of range 0..15");
        }
        throw new IllegalArgumentException("low out of range 0..15");
    }

    public static short LJIILJJIL(int i, AbstractC2373351Hog abstractC2373351Hog) {
        if ((i & 255) == i) {
            int i2 = abstractC2373351Hog.LIZIZ.LIZ;
            if ((i2 & 255) == i2) {
                return (short) ((i << 8) | i2);
            }
            throw new IllegalArgumentException("opcode out of range 0..255");
        }
        throw new IllegalArgumentException("arg out of range 0..255");
    }

    public static String LJIIJJI(AbstractC2374621Hqj abstractC2374621Hqj, int i) {
        long jLJI;
        StringBuilder sb = new StringBuilder(20);
        sb.append("#");
        if (abstractC2374621Hqj instanceof AbstractC2374651Hqm) {
            jLJI = ((AbstractC2374651Hqm) abstractC2374621Hqj).a;
        } else {
            jLJI = abstractC2374621Hqj.LJI();
        }
        if (i != 4) {
            if (i != 8) {
                if (i != 16) {
                    if (i != 32) {
                        if (i == 64) {
                            sb.append(C2374501HqX.LJFF(jLJI));
                        } else {
                            throw new RuntimeException("shouldn't happen");
                        }
                    } else {
                        sb.append(C2374501HqX.LJ((int) jLJI));
                    }
                } else {
                    sb.append(C2374501HqX.LIZJ((int) jLJI));
                }
            } else {
                sb.append(C2374501HqX.LIZIZ((int) jLJI));
            }
        } else {
            sb.append(C2374501HqX.LJI((int) jLJI));
        }
        return sb.toString();
    }

    public static void LJIJJ(InterfaceC2373301Hob interfaceC2373301Hob, short s, short s2) {
        C2373391Hok c2373391Hok = (C2373391Hok) interfaceC2373301Hob;
        c2373391Hok.LJIIJJI(s);
        c2373391Hok.LJIIJJI(s2);
    }

    public static short LJFF(int i, int i2, int i3, int i4) {
        if ((i & 15) == i) {
            if ((i2 & 15) == i2) {
                if ((i3 & 15) == i3) {
                    if ((i4 & 15) == i4) {
                        return (short) (i | (i2 << 4) | (i3 << 8) | (i4 << 12));
                    }
                    throw new IllegalArgumentException("n3 out of range 0..15");
                }
                throw new IllegalArgumentException("n2 out of range 0..15");
            }
            throw new IllegalArgumentException("n1 out of range 0..15");
        }
        throw new IllegalArgumentException("n0 out of range 0..15");
    }
}
