package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005407mb {
    public final Pair<Integer, Boolean> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2005407mb) && Intrinsics.areEqual(this.LIZ, ((C2005407mb) obj).LIZ);
    }

    public final int hashCode() {
        Pair<Integer, Boolean> pair = this.LIZ;
        if (pair == null) {
            return 0;
        }
        return pair.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesBottomUIState(moduleVisibilityEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2005407mb() {
        this(null);
    }

    public C2005407mb(Pair<Integer, Boolean> pair) {
        this.LIZ = pair;
    }
}
