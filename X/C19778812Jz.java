package X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.12Jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19778812Jz {
    public static final Map<String, C19778812Jz> LIZIZ = Collections.synchronizedMap(new HashMap());
    public String LIZ = "unCreate";

    public static C19778812Jz LIZ(String str) {
        C19778812Jz c19778812Jz;
        Map<String, C19778812Jz> map = LIZIZ;
        synchronized (map) {
            c19778812Jz = map.get(str);
            if (c19778812Jz == null) {
                c19778812Jz = new C19778812Jz();
                map.put(str, c19778812Jz);
            }
        }
        return c19778812Jz;
    }
}
