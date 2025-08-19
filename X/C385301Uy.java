package X;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.01Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C385301Uy {
    public final Map<String, CopyOnWriteArrayList<Long>> LIZ = new ConcurrentHashMap();
    public final List<String> LIZIZ;

    public C385301Uy(List<String> list) {
        this.LIZIZ = list;
        for (String str : list) {
            ((ConcurrentHashMap) this.LIZ).put(str, new CopyOnWriteArrayList());
        }
    }
}
