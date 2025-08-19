package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ihd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477740Ihd {
    public final boolean LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C477740Ihd)) {
            return false;
        }
        C477740Ihd c477740Ihd = (C477740Ihd) obj;
        return this.LIZ == c477740Ihd.LIZ && Intrinsics.areEqual(this.LIZIZ, c477740Ihd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c477740Ihd.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", keep=");
        sb.append(this.LIZIZ);
        sb.append(", disableModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C477740Ihd(boolean z, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
