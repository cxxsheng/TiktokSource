package X;

import androidx.core.util.Pools;
import java.util.ArrayList;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QF4, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QF4<T> implements Pools.Pool<T> {
    public final int LIZ;
    public final ArrayDeque<T> LIZIZ = new ArrayDeque<>();
    public final String LIZJ = "MultiLinkSimplePools";

    public final int LIZ() {
        return this.LIZIZ.size();
    }

    @Override // androidx.core.util.Pools.Pool
    public final T acquire() {
        if (this.LIZIZ.size() > 0) {
            return this.LIZIZ.removeFirst();
        }
        return null;
    }

    public C0QF4(int i) {
        this.LIZ = i;
        if (i > 0) {
            new ArrayList(i);
        } else {
            "The max pool size must be > 0".toString();
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
    }

    @Override // androidx.core.util.Pools.Pool
    public final boolean release(T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        int size = this.LIZIZ.size();
        for (int i = 0; i < size; i++) {
            if (this.LIZIZ.get(i) == instance) {
                C1484260ocP.LIZIZ(this.LIZJ, "Already in the pool!", false);
                return true;
            }
        }
        if (this.LIZIZ.size() >= this.LIZ) {
            return false;
        }
        this.LIZIZ.addLast(instance);
        return true;
    }
}
