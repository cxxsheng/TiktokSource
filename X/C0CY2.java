package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CY2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY2 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CY2)) {
            return false;
        }
        C0CY2 c0cy2 = (C0CY2) obj;
        return Intrinsics.areEqual(this.LIZ, c0cy2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cy2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cy2.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Object obj = this.LIZJ;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeRotationEvent(nleData=");
        sb.append(this.LIZ);
        sb.append(", editModelIndex=");
        sb.append(this.LIZIZ);
        sb.append(", editModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CY2(Integer num, String nleData, Object obj) {
        Intrinsics.checkNotNullParameter(nleData, "nleData");
        this.LIZ = nleData;
        this.LIZIZ = num;
        this.LIZJ = obj;
    }
}
