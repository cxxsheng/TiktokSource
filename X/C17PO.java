package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PO {
    public static final void LIZ(Throwable throwable) throws Throwable {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C17PP c17pp = C17PS.LIZ;
        c17pp.getClass();
        C17PR c17pr = new C17PR();
        Iterator<T> it = c17pp.LIZIZ.iterator();
        while (it.hasNext()) {
            ((C17PN) it.next()).LIZ(c17pr, throwable);
        }
        if (c17pr.LIZ) {
        } else {
            throw throwable;
        }
    }
}
