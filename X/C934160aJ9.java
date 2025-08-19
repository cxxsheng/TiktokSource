package X;

import com.bytedance.nita.api.NitaSchdulerType;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0aJ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934160aJ9 {
    public static final ConcurrentHashMap<NitaSchdulerType, C1F6S> LIZ = new ConcurrentHashMap<>();

    static {
        C1F6S c1f6o;
        for (NitaSchdulerType nitaSchdulerType : NitaSchdulerType.values()) {
            ConcurrentHashMap<NitaSchdulerType, C1F6S> concurrentHashMap = LIZ;
            int i = C934150aJ8.LIZ[nitaSchdulerType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    c1f6o = new C1F6O();
                } else {
                    c1f6o = new C1F6L();
                }
            } else {
                c1f6o = new C1F6O();
            }
            concurrentHashMap.put(nitaSchdulerType, c1f6o);
        }
    }
}
