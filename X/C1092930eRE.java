package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092930eRE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1092930eRE)) {
            return false;
        }
        C1092930eRE c1092930eRE = (C1092930eRE) obj;
        return Intrinsics.areEqual(this.LIZ, c1092930eRE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1092930eRE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1092930eRE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1092930eRE.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareIMInfo(sharedName=");
        sb.append(this.LIZ);
        sb.append(", sharedAuthorName=");
        sb.append(this.LIZIZ);
        sb.append(", sharedCoverUrl=");
        sb.append(this.LIZJ);
        sb.append(", msgType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1092930eRE(String str, String str2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
    }
}
