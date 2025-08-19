package X;

import com.android.dx.dex.code.LocalList;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;

/* renamed from: X.1Hoa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373291Hoa {
    public final C2373231HoU LIZ;
    public final LocalList LIZIZ;
    public final int LIZLLL;
    public final int LJ;
    public final C2372781Hnl LJFF;
    public final boolean LJI;
    public int LJII;
    public InterfaceC2373301Hob LJIIIZ;
    public PrintWriter LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public final C2371521Hlj[] LJIILIIL;
    public int LJIIIIZZ = 1;
    public final C2373391Hok LIZJ = new C2373391Hok();

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e6, code lost:
    
        r15.LIZJ.LJIIIZ(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ed, code lost:
    
        if (r15.LJIIIZ != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01f1, code lost:
    
        if (r15.LJIIJ == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f3, code lost:
    
        LIZ(1, "end sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01fe, code lost:
    
        return r15.LIZJ.LJII();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] LIZJ() {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2373291Hoa.LIZJ():byte[]");
    }

    public final void LIZLLL(int i) {
        C2373391Hok c2373391Hok = this.LIZJ;
        int i2 = c2373391Hok.LIZJ;
        c2373391Hok.LJIIIZ(2);
        this.LIZJ.LJIIL(i);
        int i3 = this.LJIIIIZZ + i;
        this.LJIIIIZZ = i3;
        if (this.LJIIIZ != null || this.LJIIJ != null) {
            LIZ(this.LIZJ.LIZJ - i2, String.format("line = %d", Integer.valueOf(i3)));
        }
    }

    public final void LJ(int i) {
        C2373391Hok c2373391Hok = this.LIZJ;
        int i2 = c2373391Hok.LIZJ;
        c2373391Hok.LJIIIZ(1);
        this.LIZJ.LJIILIIL(i);
        int i3 = this.LJII + i;
        this.LJII = i3;
        if (this.LJIIIZ != null || this.LJIIJ != null) {
            LIZ(this.LIZJ.LIZJ - i2, String.format("%04x: advance pc", Integer.valueOf(i3)));
        }
    }

    public final void LJFF(C2373221HoT c2373221HoT) {
        int i = c2373221HoT.LIZIZ.LIZJ;
        int i2 = c2373221HoT.LIZ;
        int i3 = i - this.LJIIIIZZ;
        int i4 = i2 - this.LJII;
        if (i4 >= 0) {
            if (i3 < -4 || i3 > 10) {
                LIZLLL(i3);
                i3 = 0;
            }
            int iLIZIZ = LIZIZ(i3, i4);
            if ((iLIZIZ & (-256)) > 0) {
                LJ(i4);
                iLIZIZ = LIZIZ(i3, 0);
                if ((iLIZIZ & (-256)) > 0) {
                    LIZLLL(i3);
                    iLIZIZ = LIZIZ(0, 0);
                    i4 = 0;
                    i3 = 0;
                } else {
                    i4 = 0;
                }
            }
            this.LIZJ.LJIIIZ(iLIZIZ);
            this.LJIIIIZZ += i3;
            int i5 = this.LJII + i4;
            this.LJII = i5;
            if (this.LJIIIZ != null || this.LJIIJ != null) {
                LIZ(1, String.format("%04x: line %d", Integer.valueOf(i5), Integer.valueOf(this.LJIIIIZZ)));
                return;
            }
            return;
        }
        throw new RuntimeException("Position entries must be in ascending address order");
    }

    public static int LIZIZ(int i, int i2) {
        if (i >= -4 && i <= 10) {
            return (i - (-4)) + (i2 * 15) + 10;
        }
        throw new RuntimeException("Parameter out of range");
    }

    public final void LIZ(int i, String str) {
        if (this.LJIIJJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIIJJI);
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        InterfaceC2373301Hob interfaceC2373301Hob = this.LJIIIZ;
        if (interfaceC2373301Hob != null) {
            if (!this.LJIIL) {
                i = 0;
            }
            ((C2373391Hok) interfaceC2373301Hob).LIZIZ(i, str);
        }
        PrintWriter printWriter = this.LJIIJ;
        if (printWriter != null) {
            printWriter.println(str);
        }
    }

    public C2373291Hoa(C2373231HoU c2373231HoU, LocalList localList, C2373841HpT c2373841HpT, int i, int i2, boolean z, C2373061HoD c2373061HoD) {
        this.LIZ = c2373231HoU;
        this.LIZIZ = localList;
        this.LJFF = c2373061HoD.c;
        this.LJI = z;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJIILIIL = new C2371521Hlj[i2];
    }
}
