package X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.19lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21675219lT {
    public static final CopyOnWriteArraySet<InterfaceC21675519lW> LIZ = new CopyOnWriteArraySet<>();
    public static final Map<String, InterfaceC21675519lW> LIZIZ = new ConcurrentHashMap();

    public static void LIZ(C21675619lX c21675619lX) {
        if (c21675619lX == null) {
            return;
        }
        CopyOnWriteArraySet<InterfaceC21675519lW> copyOnWriteArraySet = LIZ;
        if (copyOnWriteArraySet.isEmpty()) {
            return;
        }
        Iterator<InterfaceC21675519lW> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c21675619lX);
        }
    }
}
