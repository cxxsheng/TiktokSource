package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1ANW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ANW {
    public int LIZ;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public final Map<String, Long> LIZLLL = new LinkedHashMap();
    public final Map<String, Long> LJ = new LinkedHashMap();
    public boolean LJFF;

    public final void LIZ(int i) {
        if (this.LIZ != i) {
            this.LIZ = i;
            this.LIZIZ = 0L;
            this.LIZJ = 0L;
            ((LinkedHashMap) this.LIZLLL).clear();
            ((LinkedHashMap) this.LJ).clear();
            this.LJFF = false;
            ((LinkedHashMap) this.LIZLLL).clear();
            ((LinkedHashMap) this.LJ).clear();
        }
    }
}
