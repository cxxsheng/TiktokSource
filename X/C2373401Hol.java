package X;

import java.util.BitSet;

/* renamed from: X.1Hol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373401Hol extends C2372961Ho3 implements InterfaceC2373251HoW {
    public static final C2373401Hol c = new C2373401Hol(0);

    public final int LJII() {
        int length = this.b.length;
        int iLIZLLL = 0;
        for (int i = 0; i < length; i++) {
            iLIZLLL += getType(i).LIZLLL();
        }
        return iLIZLLL;
    }

    public C2373401Hol(int i) {
        super(i);
    }

    public final C2372881Hnv LJI(int i) {
        return (C2372881Hnv) LIZLLL(i);
    }

    @Override // X.InterfaceC2373251HoW
    public final C2372761Hnj getType(int i) {
        C2372761Hnj type = LJI(i).getType();
        type.getClass();
        return type;
    }

    public final C2373401Hol LJIIJ(int i) {
        int length = this.b.length;
        if (length == 0) {
            return this;
        }
        C2373401Hol c2373401Hol = new C2373401Hol(length);
        int i2 = 0;
        do {
            C2372881Hnv c2372881HnvLJII = (C2372881Hnv) LIZLLL(i2);
            if (i != 0) {
                c2372881HnvLJII = c2372881HnvLJII.LJII(c2372881HnvLJII.a + i);
            }
            c2373401Hol.LJ(i2, c2372881HnvLJII);
            i2++;
        } while (i2 < length);
        if (!this.a) {
            c2373401Hol.a = false;
        }
        return c2373401Hol;
    }

    public static C2373401Hol LJIIIIZZ(C2372881Hnv c2372881Hnv, C2372881Hnv c2372881Hnv2) {
        C2373401Hol c2373401Hol = new C2373401Hol(2);
        c2373401Hol.LJ(0, c2372881Hnv);
        c2373401Hol.LJ(1, c2372881Hnv2);
        return c2373401Hol;
    }

    public final C2373401Hol LJIIIZ(boolean z, BitSet bitSet) {
        int length = this.b.length;
        if (length == 0) {
            return this;
        }
        C2373431Hoo c2373431Hoo = new C2373431Hoo(this, bitSet, z);
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881HnvLJII = (C2372881Hnv) c2373431Hoo.LIZIZ.LIZLLL(i);
            BitSet bitSet2 = c2373431Hoo.LIZ;
            if (bitSet2 == null || !bitSet2.get(i)) {
                c2372881HnvLJII = c2372881HnvLJII.LJII(c2373431Hoo.LIZJ);
                if (!c2373431Hoo.LJ) {
                    c2373431Hoo.LIZJ += c2372881HnvLJII.LIZJ();
                }
            }
            c2373431Hoo.LJ = false;
            c2373431Hoo.LIZLLL.LJ(i, c2372881HnvLJII);
        }
        if (!c2373431Hoo.LIZIZ.a) {
            c2373431Hoo.LIZLLL.a = false;
        }
        return c2373431Hoo.LIZLLL;
    }
}
