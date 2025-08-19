package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564415Sd {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final List<String> LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final String LJIILL;
    public final List<C15SO> LJIILLIIL;
    public final long LJIIZILJ;

    public C20564415Sd(long j, long j2, long j3, String str, boolean z, long j4, long j5, long j6, long j7, int i, List list, boolean z2, int i2, int i3, String str2, List list2, long j8, int i4) {
        Object obj;
        long j9 = j5;
        long j10 = j4;
        String str3 = str;
        long j11 = j3;
        boolean z3 = z;
        long j12 = j2;
        int i5 = i3;
        List list3 = list2;
        List list4 = list;
        int i6 = i2;
        long j13 = j7;
        long j14 = j8;
        long j15 = j6;
        long j16 = (i4 & 1) != 0 ? 0L : j;
        j12 = (i4 & 2) != 0 ? 0L : j12;
        j11 = (i4 & 4) != 0 ? 0L : j11;
        str3 = (i4 & 8) != 0 ? null : str3;
        z3 = (i4 & 16) != 0 ? true : z3;
        j10 = (i4 & 32) != 0 ? 0L : j10;
        j9 = (i4 & 64) != 0 ? 0L : j9;
        j15 = (i4 & 128) != 0 ? 0L : j15;
        j13 = (i4 & 256) != 0 ? 0L : j13;
        if ((i4 & 2048) != 0) {
            obj = "";
        } else {
            obj = null;
        }
        list4 = (i4 & 8192) != 0 ? null : list4;
        i6 = (32768 & i4) != 0 ? 0 : i6;
        i5 = (65536 & i4) != 0 ? 0 : i5;
        String str4 = (131072 & i4) == 0 ? str2 : "";
        list3 = (262144 & i4) != 0 ? null : list3;
        j14 = (i4 & 524288) != 0 ? 0L : j14;
        Object filters = obj;
        Intrinsics.checkNotNullParameter(filters, "filters");
        String extra = str4;
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = j16;
        this.LIZIZ = j12;
        this.LIZJ = j11;
        this.LIZLLL = str3;
        this.LJ = z3;
        this.LJFF = j10;
        this.LJI = j9;
        this.LJII = j15;
        this.LJIIIIZZ = j13;
        this.LJIIIZ = "2";
        this.LJIIJ = i;
        this.LJIIJJI = list4;
        this.LJIIL = z2;
        this.LJIILIIL = i6;
        this.LJIILJJIL = i5;
        this.LJIILL = str4;
        this.LJIILLIIL = list3;
        this.LJIIZILJ = j14;
    }
}
