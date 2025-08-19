package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005507mc {
    public final Pair<Integer, Boolean> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2005507mc) && Intrinsics.areEqual(this.LIZ, ((C2005507mc) obj).LIZ);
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
        sb.append("MemoriesTopUIState(moduleVisibilityEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2005507mc() {
        this(null);
    }

    public C2005507mc(Pair<Integer, Boolean> pair) {
        this.LIZ = pair;
    }
}
