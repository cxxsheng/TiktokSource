package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZI {
    public final boolean LIZ = false;
    public final Set<C19281610Ot> LIZIZ;
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZI)) {
            return false;
        }
        C0CZI c0czi = (C0CZI) obj;
        return this.LIZ == c0czi.LIZ && Intrinsics.areEqual(this.LIZIZ, c0czi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0czi.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Set<C19281610Ot> set = this.LIZIZ;
        int iHashCode = (i + (set == null ? 0 : set.hashCode())) * 31;
        List<Integer> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(showSubTab=");
        sb.append(this.LIZ);
        sb.append(", profileSubTabList=");
        sb.append(this.LIZIZ);
        sb.append(", initTabList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZI(List list, Set set) {
        this.LIZIZ = set;
        this.LIZJ = list;
    }
}
