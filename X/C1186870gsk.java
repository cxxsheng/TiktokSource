package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186870gsk {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public String LJFF;

    public C1186870gsk() {
        this(null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1186870gsk)) {
            return false;
        }
        C1186870gsk c1186870gsk = (C1186870gsk) obj;
        return Intrinsics.areEqual(this.LIZ, c1186870gsk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1186870gsk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1186870gsk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1186870gsk.LIZLLL) && this.LJ == c1186870gsk.LJ && Intrinsics.areEqual(this.LJFF, c1186870gsk.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str5 = this.LJFF;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiInfo(locationName=");
        sb.append(this.LIZ);
        sb.append(", locationId=");
        sb.append(this.LIZIZ);
        sb.append(", userAddressId=");
        sb.append(this.LIZJ);
        sb.append(", bizName=");
        sb.append(this.LIZLLL);
        sb.append(", hasSelectedAddress=");
        sb.append(this.LJ);
        sb.append(", selectedSpeedText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1186870gsk(String str, String str2, String str3, String str4, String str5, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        str5 = (i & 32) != 0 ? null : str5;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = false;
        this.LJFF = str5;
    }
}
