package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;

/* renamed from: X.1Aof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194981Aof {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final C2194581Ao1 LJI;

    public C2194981Aof() {
        this(0, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public C2194981Aof(int i, String str, String str2, Long l, String str3, String str4, C2194581Ao1 c2194581Ao1, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        l = (i2 & 8) != 0 ? null : l;
        str3 = (i2 & 16) != 0 ? null : str3;
        str4 = (i2 & 32) != 0 ? null : str4;
        c2194581Ao1 = (i2 & 64) != 0 ? null : c2194581Ao1;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = c2194581Ao1;
    }
}
