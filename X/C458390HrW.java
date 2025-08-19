package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.0HrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458390HrW<E> implements Iterable<E> {
    public final WeakHashMap<E, Object> a = new WeakHashMap<>();
    public final Object b = new Object();

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        ArrayList arrayList = new ArrayList(this.a.size());
        for (E e : this.a.keySet()) {
            if (e != null) {
                arrayList.add(e);
            }
        }
        return arrayList.iterator();
    }
}
