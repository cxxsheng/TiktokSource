package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471160oHH {

    @SerializedName("originalPrice")
    public final String LIZ;

    @SerializedName("currentPrice")
    public final String LIZIZ;

    @SerializedName("currentPrefix")
    public final String LIZJ;

    @SerializedName("currentSuffix")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471160oHH)) {
            return false;
        }
        C1471160oHH c1471160oHH = (C1471160oHH) obj;
        return Intrinsics.areEqual(this.LIZ, c1471160oHH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1471160oHH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1471160oHH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1471160oHH.LIZLLL);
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
        sb.append("MemoryProductPriceInfo(originalPrice=");
        sb.append(this.LIZ);
        sb.append(", currentPrice=");
        sb.append(this.LIZIZ);
        sb.append(", currentPrefix=");
        sb.append(this.LIZJ);
        sb.append(", currentSuffix=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471160oHH() {
        this(null, null, null, null);
    }

    public C1471160oHH(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
