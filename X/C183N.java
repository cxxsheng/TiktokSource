package X;

import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: X.183N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183N<T> {
    public final Pools.SimplePool LIZ = new Pools.SimplePool(10);
    public final RenamedSimpleArrayMap<T, ArrayList<T>> LIZIZ = new RenamedSimpleArrayMap<>();
    public final ArrayList<T> LIZJ = new ArrayList<>();
    public final HashSet<T> LIZLLL = new HashSet<>();

    public final void LIZ(T t2, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t2)) {
            return;
        }
        if (!hashSet.contains(t2)) {
            hashSet.add(t2);
            ArrayList<T> arrayList2 = this.LIZIZ.get(t2);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    LIZ(arrayList2.get(i), arrayList, hashSet);
                }
            }
            hashSet.remove(t2);
            arrayList.add(t2);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }
}
