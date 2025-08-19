package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048090dGu {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C1048090dGu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048090dGu)) {
            return false;
        }
        C1048090dGu c1048090dGu = (C1048090dGu) obj;
        return Intrinsics.areEqual(this.LIZ, c1048090dGu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1048090dGu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048090dGu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048090dGu.LIZLLL);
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
        sb.append("MergeParam(mergeServiceId=");
        sb.append(this.LIZ);
        sb.append(", insertMergeIds=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", insertCid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048090dGu(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
