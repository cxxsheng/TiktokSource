package X;

import androidx.collection.RenamedSparseArrayCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882740YdJ<DATA, CREATE_PARAM, BIND_PARAM> {
    public final Set<Integer> LIZIZ = new HashSet();
    public final RenamedSparseArrayCompat<C0YQQ<DATA, CREATE_PARAM, BIND_PARAM>> LIZJ = new RenamedSparseArrayCompat<>(10);
    public final AtomicInteger LIZ = new AtomicInteger(256);

    public final void LIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            if (this.LIZJ.valueAt(i) != null) {
                this.LIZJ.valueAt(i).LIZIZ(recyclerView);
            }
        }
    }
}
