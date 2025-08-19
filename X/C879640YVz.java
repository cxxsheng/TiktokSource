package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879640YVz {
    public final List<String> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C879640YVz)) {
            return false;
        }
        C879640YVz c879640YVz = (C879640YVz) obj;
        return Intrinsics.areEqual(this.LIZ, c879640YVz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c879640YVz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c879640YVz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c879640YVz.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Img(srcList=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", fallBack=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C879640YVz(Integer num, Integer num2, Integer num3, List list) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
