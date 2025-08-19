package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0jLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281780jLp {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final Map LIZ() {
        HashMap map = new HashMap();
        map.put("avg_pow", Integer.valueOf(this.LIZIZ));
        map.put("max_pow", Integer.valueOf(this.LIZ));
        int i = this.LIZJ;
        if (i > 0) {
            map.put("over_pow", Integer.valueOf(i));
        }
        return map;
    }
}
