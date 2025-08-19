package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XE<T> {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XE)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcgResponse(data=");
        sb.append((Object) null);
        sb.append(", code=");
        sb.append(0);
        sb.append(", msg=");
        sb.append((String) null);
        sb.append(", success=");
        sb.append(false);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
