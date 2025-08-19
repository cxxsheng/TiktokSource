package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;

/* renamed from: X.0Czw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336210Czw {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C336210Czw() {
        this(null, null, null, null, null, 0, false, NitaOptAB.OPEN_ALL);
    }

    public C336210Czw(Integer num, String str, String str2, String str3, Boolean bool, int i, boolean z, int i2) {
        num = (i2 & 1) != 0 ? null : num;
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        str3 = (i2 & 8) != 0 ? null : str3;
        bool = (i2 & 16) != 0 ? null : bool;
        i = (i2 & 32) != 0 ? 1 : i;
        z = (i2 & 64) != 0 ? false : z;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = bool;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = "add_cart_guide_show_date";
        this.LJIIIIZZ = "add_cart_guide_show_times";
    }
}
