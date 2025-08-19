package X;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20465914vu {
    public static InterfaceC20340614bh LIZ;
    public static boolean LIZIZ;
    public static C20466614w1 LIZJ;
    public static boolean LJFF;
    public static final C20465914vu LJI = new C20465914vu();
    public static final ConcurrentHashMap<String, List<C20466214vx>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, List<C20466514w0>> LJ = new ConcurrentHashMap<>();

    public static void LIZ(C20466214vx listener) {
        List<C20466214vx> listPutIfAbsent;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashMap<String, List<C20466214vx>> concurrentHashMap = LIZLLL;
        List<C20466214vx> copyOnWriteArrayList = concurrentHashMap.get(listener.LIZIZ);
        if (copyOnWriteArrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(listener.LIZIZ, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = listPutIfAbsent;
        }
        copyOnWriteArrayList.add(listener);
    }
}
