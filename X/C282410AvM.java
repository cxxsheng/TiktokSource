package X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0AvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282410AvM {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public static boolean LIZIZ = false;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Set<String> set) {
        if (LIZIZ) {
            HashSet hashSet = (HashSet) set;
            if (hashSet.size() != 0) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    LIZ.put(it.next(), Boolean.TRUE);
                }
            }
        }
    }
}
