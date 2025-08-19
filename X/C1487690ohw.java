package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487690ohw implements InterfaceC1779906rK {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1487690ohw) && Intrinsics.areEqual(this.LIZ, ((C1487690ohw) obj).LIZ);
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
        sb.append("CommonGuideActionHandleSchema(schema=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1487690ohw(String str) {
        this.LIZ = str;
    }
}
