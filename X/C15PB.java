package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PB implements C15PC {
    public final C15PA LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C15PB) && Intrinsics.areEqual(this.LIZ, ((C15PB) obj).LIZ);
    }

    public final int hashCode() {
        C15PA c15pa = this.LIZ;
        if (c15pa == null) {
            return 0;
        }
        return c15pa.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTitleOldState(commentSkuVO=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15PB() {
        this(null);
    }

    public C15PB(C15PA c15pa) {
        this.LIZ = c15pa;
    }
}
