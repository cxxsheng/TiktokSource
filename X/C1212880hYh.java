package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212880hYh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212880hYh)) {
            return false;
        }
        C1212880hYh c1212880hYh = (C1212880hYh) obj;
        return Intrinsics.areEqual(this.LIZ, c1212880hYh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1212880hYh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1212880hYh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1212880hYh.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartSearchSessionContext(businessName=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", labelName=");
        sb.append(this.LIZJ);
        sb.append(", searchId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1212880hYh(String businessName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = businessName;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
