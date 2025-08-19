package X;

import java.util.List;
import java.util.Map;

/* renamed from: X.1GNM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNM {
    public final int LIZ;
    public final String LIZIZ;
    public final Map<String, List<String>> LIZJ;
    public final long LIZLLL = System.currentTimeMillis();
    public final C1GOU LJ;
    public final Throwable LJFF;

    public static C1GNM LIZ(Throwable th, C1GOU c1gou) {
        return new C1GNM(-1, th.getMessage(), null, c1gou, th);
    }

    public C1GNM(int i, String str, Map<String, List<String>> map, C1GOU c1gou, Throwable th) {
        this.LIZ = -1;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LJ = c1gou;
        this.LJFF = th;
    }
}
