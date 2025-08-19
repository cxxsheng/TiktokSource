package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487700ohx implements InterfaceC1487730oi0 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1487700ohx) && Intrinsics.areEqual(this.LIZ, ((C1487700ohx) obj).LIZ);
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
        sb.append("CommonGuideStateHandleSchema(schema=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1487700ohx(String str) {
        this.LIZ = str;
    }
}
