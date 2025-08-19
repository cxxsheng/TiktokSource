package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LG {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01LG)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 0 + ((int) 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPlayerSeekTo(aid=");
        sb.append((String) null);
        sb.append(", targetPosition=");
        sb.append(0L);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
