package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968810bD2 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968810bD2)) {
            return false;
        }
        C968810bD2 c968810bD2 = (C968810bD2) obj;
        return Intrinsics.areEqual(this.LIZ, c968810bD2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968810bD2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968810bD2.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterRecord(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", followStatus=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968810bD2(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
