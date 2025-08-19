package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582430Mm6 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C582430Mm6) && Intrinsics.areEqual(this.LIZ, ((C582430Mm6) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListEngineEventConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C582430Mm6(String str) {
        this.LIZ = str;
    }
}
