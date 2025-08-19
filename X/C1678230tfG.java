package X;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0tfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1678230tfG<T> {
    public final List<T> a = new CopyOnWriteArrayList();

    public final void LJI(T t2) {
        if (t2 == null) {
            return;
        }
        ((CopyOnWriteArrayList) this.a).remove(t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(InterfaceC791210Uu4<T> interfaceC791210Uu4) {
        Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                interfaceC791210Uu4.accept(next);
            }
        }
    }

    public final void LJFF(T t2) {
        if (t2 == null || ((CopyOnWriteArrayList) this.a).contains(t2)) {
            return;
        }
        ((CopyOnWriteArrayList) this.a).add(t2);
    }
}
