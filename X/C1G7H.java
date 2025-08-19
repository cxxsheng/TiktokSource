package X;

import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: X.1G7H, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7H {
    public long LIZJ;
    public String LIZLLL;
    public final HashMap<String, Long> LIZ = new HashMap<>();
    public final HashMap<String, String> LIZIZ = new HashMap<>();
    public final LinkedList<String[]> LJ = new LinkedList<>();
    public final LinkedList<long[]> LJFF = new LinkedList<>();

    public final void LIZIZ(String str) {
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = str;
    }

    public final void LIZ(String str) {
        if (str.equals(this.LIZLLL)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
            if (this.LIZ.containsKey(str) && jCurrentTimeMillis < this.LIZ.get(str).longValue()) {
                return;
            } else {
                this.LIZ.put(str, Long.valueOf(jCurrentTimeMillis));
            }
        } else if (this.LIZIZ.isEmpty()) {
            this.LIZIZ.put("last", this.LIZLLL);
            this.LIZIZ.put("current", str);
        }
        this.LIZLLL = null;
    }
}
