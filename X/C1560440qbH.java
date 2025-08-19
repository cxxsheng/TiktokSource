package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0qbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560440qbH {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final Map<String, C1560560qbT> LJIIJ = new HashMap();

    public final C1560560qbT LIZ(boolean z) {
        String str;
        if (z) {
            str = "patch_";
        } else {
            str = "full_";
        }
        C1560560qbT c1560560qbT = (C1560560qbT) ((HashMap) this.LJIIJ).get(str);
        if (c1560560qbT == null) {
            C1560560qbT c1560560qbT2 = new C1560560qbT(str);
            ((HashMap) this.LJIIJ).put(str, c1560560qbT2);
            return c1560560qbT2;
        }
        return c1560560qbT;
    }
}
