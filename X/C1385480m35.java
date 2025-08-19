package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385480m35 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1385480m35)) {
            return false;
        }
        C1385480m35 c1385480m35 = (C1385480m35) obj;
        return Intrinsics.areEqual(this.LIZ, c1385480m35.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1385480m35.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1385480m35.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1385480m35.LIZLLL) && Intrinsics.areEqual(this.LJ, c1385480m35.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditRedPacketBean(redPacketOrderId=");
        sb.append(this.LIZ);
        sb.append(", redPacketId=");
        sb.append(this.LIZIZ);
        sb.append(", couponId=");
        sb.append(this.LIZJ);
        sb.append(", redPacketNum=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1385480m35() {
        this(null, null, null, 0, null);
    }

    public C1385480m35(String str, String str2, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
    }
}
