package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0cZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021450cZw {
    public static final void LIZ(Map map, Object obj, Object obj2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(obj) == null) {
            concurrentHashMap.put(obj, obj2);
        }
    }
}
