package X;

import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1B0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202071B0g {
    public static final List<InterfaceC2202081B0h> LIZ = new ArrayList();
    public static List<C320300CaH> LIZIZ;
    public static Throwable LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static Disposable LJFF;
    public static boolean LJI;

    public static void LIZ(Throwable th) {
        LIZIZ = null;
        LIZLLL = 0L;
        LJ = 0L;
        LIZJ = th;
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2202081B0h) it.next()).onError(th);
        }
    }
}
