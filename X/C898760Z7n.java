package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898760Z7n {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898760Z7n)) {
            return false;
        }
        C898760Z7n c898760Z7n = (C898760Z7n) obj;
        return Intrinsics.areEqual(this.LIZ, c898760Z7n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c898760Z7n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c898760Z7n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c898760Z7n.LIZLLL) && Intrinsics.areEqual(this.LJ, c898760Z7n.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOptimizeRequestContext(keyword=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", searchId=");
        sb.append(this.LIZLLL);
        sb.append(", subScene=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C898760Z7n(String str, String str2, String str3, String str4, int i) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (String) null);
    }

    public C898760Z7n(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
