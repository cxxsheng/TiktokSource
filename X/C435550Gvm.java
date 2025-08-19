package X;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Gvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435550Gvm {
    public static C435550Gvm LJFF;
    public final Map<C435570Gvo, CopyOnWriteArrayList<C435590Gvq>> LIZ;
    public final List<C435570Gvo> LIZIZ;
    public final C435620Gvt LIZJ;
    public final C435540Gvl LIZLLL;
    public final C435600Gvr LJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Gvt] */
    public C435550Gvm() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.LIZ = concurrentHashMap;
        this.LJ = new C435600Gvr(concurrentHashMap);
        this.LIZLLL = new C435540Gvl(this);
        this.LIZJ = new ThreadLocal<Queue<C435570Gvo>>() { // from class: X.0Gvt
            @Override // java.lang.ThreadLocal
            public final Queue<C435570Gvo> initialValue() {
                return new ConcurrentLinkedQueue();
            }
        };
        this.LIZIZ = Collections.synchronizedList(new LinkedList());
    }
}
