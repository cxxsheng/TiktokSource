package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C412101cC {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412101cC)) {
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
        sb.append("NetworkPrefetchRequest(path=");
        sb.append((String) null);
        sb.append(", params=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
