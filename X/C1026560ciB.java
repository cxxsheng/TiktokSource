package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026560ciB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026560ciB)) {
            return false;
        }
        C1026560ciB c1026560ciB = (C1026560ciB) obj;
        return Intrinsics.areEqual(this.LIZ, c1026560ciB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026560ciB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026560ciB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026560ciB.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageProductModel(commodityId=");
        sb.append(this.LIZ);
        sb.append(", commodityType=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", anchorType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1026560ciB() {
        this(null, null, null, null);
    }

    public C1026560ciB(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
