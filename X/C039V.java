package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039V {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C039V) && Intrinsics.areEqual(this.LIZ, ((C039V) obj).LIZ);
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
        sb.append("ReportLiveFeedEvent(roomId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C039V() {
        this(null);
    }

    public C039V(String str) {
        this.LIZ = str;
    }
}
