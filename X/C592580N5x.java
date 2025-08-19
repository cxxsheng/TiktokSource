package X;

import java.util.Map;

/* renamed from: X.0N5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592580N5x {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public Map<String, ? extends Object> LJFF;

    public C592580N5x() {
        this(null, null, null, null, null, null, 63);
    }

    public C592580N5x(String str, String str2, String str3, String str4, Integer num, Map map, int i) {
        str = (i & 1) != 0 ? "" : str;
        num = (i & 2) != 0 ? null : num;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        map = (i & 32) != 0 ? null : map;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = map;
    }
}
