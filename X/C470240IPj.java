package X;

import android.util.SparseArray;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470240IPj {
    public final ConcurrentHashMap<Integer, Integer> LIZ = new ConcurrentHashMap<>();

    public final SparseArray<Integer> LIZJ() {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        for (Map.Entry<Integer, Integer> entry : this.LIZ.entrySet()) {
            sparseArray.append(entry.getKey().intValue(), entry.getValue());
        }
        return sparseArray;
    }

    public final Integer LIZ(int i) {
        return this.LIZ.get(Integer.valueOf(i));
    }

    public final void LIZIZ(int i, int i2) {
        this.LIZ.put(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
