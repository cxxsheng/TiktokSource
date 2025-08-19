package X;

/* renamed from: X.0dKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050590dKw {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public Integer LJIIIZ;
    public final String LJIIJ;

    public C1050590dKw() {
        this(0L, 0L, null, null, null, 2047);
    }

    public C1050590dKw(long j, long j2, String str, Integer num, String str2, int i) {
        long j3;
        long j4;
        String str3;
        String str4;
        String str5;
        String str6 = str;
        Integer num2 = num;
        j = (i & 1) != 0 ? 0L : j;
        j2 = (i & 2) != 0 ? 0L : j2;
        if ((i & 4) != 0) {
            j3 = 20;
        } else {
            j3 = 0;
        }
        if ((i & 8) != 0) {
            j4 = 1;
        } else {
            j4 = 0;
        }
        if ((i & 32) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = "aweme_comment";
        } else {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        str6 = (i & 256) != 0 ? "" : str6;
        num2 = (i & 512) != 0 ? null : num2;
        String str7 = (i & 1024) == 0 ? str2 : "";
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = 0L;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = num2;
        this.LJIIJ = str7;
    }
}
