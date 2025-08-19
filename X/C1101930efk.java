package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0efk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1101930efk<T> {
    public T LIZ = null;
    public final ArrayList<InterfaceC1101920efj<T>> LIZIZ = new ArrayList<>();

    public C1101930efk(int i) {
    }

    public void LIZJ(InterfaceC1101920efj<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.LIZIZ) {
            if (this.LIZIZ.contains(observer)) {
                this.LIZIZ.remove(observer);
            }
        }
    }

    public void LIZ(InterfaceC1101920efj<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.LIZIZ) {
            if (!this.LIZIZ.contains(observer)) {
                this.LIZIZ.add(observer);
            }
        }
        T t2 = this.LIZ;
        if (t2 != null) {
            observer.onChange(t2);
        }
    }

    public final void LIZIZ(T t2) {
        ArrayList arrayList;
        synchronized (this.LIZIZ) {
            this.LIZ = t2;
            arrayList = new ArrayList(this.LIZIZ);
        }
        T t3 = this.LIZ;
        if (t3 != null) {
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ((InterfaceC1101920efj) it.next()).onChange(t3);
            }
        }
    }
}
