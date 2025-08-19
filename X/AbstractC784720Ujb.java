package X;

import java.util.HashMap;

/* renamed from: X.0Ujb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC784720Ujb extends AbstractC784700UjZ {
    public final HashMap<String, Long> LIZIZ = new HashMap<>();

    public final void LIZJ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lRemove = this.LIZIZ.remove(str);
        if (lRemove != null) {
            if (lRemove.longValue() >= jCurrentTimeMillis) {
                C784770Ujg c784770Ujg = C784770Ujg.LIZ;
                C3061010m.LIZ();
                return;
            } else {
                this.LIZ.put(str, Long.valueOf(jCurrentTimeMillis - lRemove.longValue()));
                return;
            }
        }
        this.LIZIZ.put(str, Long.valueOf(jCurrentTimeMillis));
    }
}
