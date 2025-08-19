package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NQ {
    public final Boolean LIZ;

    public C01NQ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NQ) && Intrinsics.areEqual(this.LIZ, ((C01NQ) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniNoteNextButtonStates(test=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NQ(int i) {
        this.LIZ = null;
    }
}
