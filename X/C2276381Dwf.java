package X;

import X.InterfaceC2276401Dwh;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276381Dwf<T extends InterfaceC2276401Dwh> {
    public final ArrayList<T> LIZ = new ArrayList<>();

    public final void LIZ(T listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            if (LIZJ(listener) == null) {
                this.LIZ.add(listener);
            }
        }
    }

    public final void LIZIZ(InterfaceC2276391Dwg<T> callable) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(callable, "callable");
        synchronized (this) {
            arrayList = new ArrayList(this.LIZ);
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            callable.LIZ((InterfaceC2276401Dwh) next);
        }
    }

    public final T LIZJ(T t2) {
        synchronized (this) {
            Iterator<T> it = this.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                T next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                T t3 = next;
                if (Intrinsics.areEqual(t2, t3)) {
                    return t3;
                }
            }
            return null;
        }
    }
}
