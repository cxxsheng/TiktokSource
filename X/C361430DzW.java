package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361430DzW {
    public final Integer LIZ;
    public final Float LIZIZ;
    public final List<Integer> LIZJ;

    public C361430DzW() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361430DzW)) {
            return false;
        }
        C361430DzW c361430DzW = (C361430DzW) obj;
        return Intrinsics.areEqual(this.LIZ, c361430DzW.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c361430DzW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c361430DzW.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        List<Integer> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallGulTitleUi(color=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(", padding=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361430DzW(List list) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = list;
    }
}
