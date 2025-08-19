package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084R {
    public final String LIZ;
    public final List<C563210LwC> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084R)) {
            return false;
        }
        C084R c084r = (C084R) obj;
        return Intrinsics.areEqual(this.LIZ, c084r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c084r.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C563210LwC> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public C084R() {
        this("", null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteActivityConfigDsl(activityId=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C084R(String str, List<C563210LwC> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
