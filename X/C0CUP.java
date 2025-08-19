package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CUP {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CUP)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisableSchemaConfig(host=");
        sb.append((String) null);
        sb.append(", condition=");
        sb.append((String) null);
        sb.append(", tips=");
        sb.append((String) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
