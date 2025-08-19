package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Ca2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320150Ca2 {
    public final int LIZ;
    public final String LIZIZ;
    public final Object LIZJ;

    static {
        new Object() { // from class: X.0Ca3
        };
    }

    public final Map<String, Object> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg", Integer.valueOf(this.LIZ));
        linkedHashMap.put("code", this.LIZIZ);
        linkedHashMap.put("data", this.LIZJ);
        return linkedHashMap;
    }

    public C320150Ca2(Object obj, String str, int i) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = obj;
    }
}
