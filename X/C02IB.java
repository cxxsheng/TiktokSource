package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02IB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IB {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02IB)) {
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
        sb.append("PermitLinkPublicScreenEvent(user=");
        sb.append((Object) null);
        sb.append(", source=");
        sb.append((String) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
