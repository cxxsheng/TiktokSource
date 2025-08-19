package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1986007jT {
    public final String LIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1986007jT) && Intrinsics.areEqual(this.LIZ, ((C1986007jT) obj).LIZ);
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
        sb.append("SecId(SecId=");
        sb.append((Object) this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
