package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003660c7F {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1003660c7F() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1003660c7F)) {
            return false;
        }
        C1003660c7F c1003660c7F = (C1003660c7F) obj;
        return Intrinsics.areEqual(this.LIZ, c1003660c7F.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1003660c7F.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1003660c7F.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1003660c7F.LIZLLL) && Intrinsics.areEqual(this.LJ, c1003660c7F.LJ);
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
        sb.append("PoiAddressInfo(province=");
        sb.append(this.LIZ);
        sb.append(", city=");
        sb.append(this.LIZIZ);
        sb.append(", cityCode=");
        sb.append(this.LIZJ);
        sb.append(", district=");
        sb.append(this.LIZLLL);
        sb.append(", districtCode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1003660c7F(int i) {
        this("", "", "", "", "");
    }

    public C1003660c7F(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
