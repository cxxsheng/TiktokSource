package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371701Ps {
    public final Map<String, String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C371701Ps) && Intrinsics.areEqual(this.LIZ, ((C371701Ps) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadOperationHandleExtra(reqExtra=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C371701Ps() {
        this(null);
    }

    public C371701Ps(Map<String, String> map) {
        this.LIZ = map;
    }
}
