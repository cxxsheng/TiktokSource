package X;

import java.util.Map;

/* renamed from: X.0IAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C466390IAo {
    public final Map<String, String> LIZ;
    public final long LIZIZ = System.currentTimeMillis();

    public final boolean LIZ() {
        if (System.currentTimeMillis() - this.LIZIZ < 1800000) {
            return true;
        }
        return false;
    }

    public C466390IAo(Map<String, String> map) {
        this.LIZ = map;
    }
}
