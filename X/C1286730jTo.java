package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0jTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286730jTo {
    public Map<String, C1286980jUD> LIZ;
    public Map<String, C1286980jUD> LIZIZ;
    public final int LIZJ = Math.min(3, 25);
    public int LIZLLL = 0;

    public final synchronized void LIZ(long j, String str, String str2) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new HashMap();
        }
        if (((HashMap) this.LIZIZ).containsKey(str)) {
            C1286980jUD c1286980jUD = (C1286980jUD) ((HashMap) this.LIZIZ).get(str);
            c1286980jUD.d++;
            c1286980jUD.e = System.currentTimeMillis();
            int i = c1286980jUD.d;
            if (i > this.LIZLLL) {
                this.LIZLLL = i;
            }
        } else {
            Map<String, C1286980jUD> map = this.LIZ;
            if (map != null) {
                long j2 = Long.MAX_VALUE;
                String str3 = null;
                if (((HashMap) map).containsKey(str)) {
                    C1286980jUD c1286980jUD2 = (C1286980jUD) ((HashMap) this.LIZ).get(str);
                    int i2 = c1286980jUD2.d;
                    c1286980jUD2.d = i2 + 1;
                    c1286980jUD2.e = System.currentTimeMillis();
                    if (i2 > this.LIZJ) {
                        ((HashMap) this.LIZ).remove(str);
                        if (((HashMap) this.LIZIZ).size() >= 20) {
                            long jCurrentTimeMillis = ((System.currentTimeMillis() - 0) / 2) + 0;
                            for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
                                if (((C1286980jUD) entry.getValue()).e < jCurrentTimeMillis && ((C1286980jUD) entry.getValue()).d < j2) {
                                    j2 = ((C1286980jUD) entry.getValue()).d;
                                    str3 = ((C1286980jUD) entry.getValue()).a;
                                }
                            }
                            if (str3 != null) {
                                ((HashMap) this.LIZIZ).remove(str3);
                            }
                        }
                        ((HashMap) this.LIZIZ).put(str, c1286980jUD2);
                    }
                } else {
                    if (((HashMap) this.LIZ).size() >= 50) {
                        for (Map.Entry entry2 : ((HashMap) this.LIZ).entrySet()) {
                            if (((C1286980jUD) entry2.getValue()).e < j2) {
                                j2 = ((C1286980jUD) entry2.getValue()).e;
                                str3 = ((C1286980jUD) entry2.getValue()).a;
                            }
                        }
                        if (str3 != null) {
                            ((HashMap) this.LIZ).remove(str3);
                        }
                    }
                    ((HashMap) this.LIZ).put(str, new C1286980jUD(str, j, str2));
                }
            } else {
                HashMap map2 = new HashMap();
                this.LIZ = map2;
                map2.put(str, new C1286980jUD(str, j, str2));
            }
        }
    }
}
