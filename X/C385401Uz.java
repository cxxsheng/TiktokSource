package X;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.01Uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C385401Uz {
    public final Map<String, CopyOnWriteArrayList<Long>> LIZ = new ConcurrentHashMap();

    public C385401Uz(List<String> list) {
        for (String str : list) {
            ((ConcurrentHashMap) this.LIZ).put(str, new CopyOnWriteArrayList());
        }
    }
}
