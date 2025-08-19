package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQC {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("product_name")
    public final String LIZIZ;

    @SerializedName("start_time")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AQC)) {
            return false;
        }
        C0AQC c0aqc = (C0AQC) obj;
        return Intrinsics.areEqual(this.LIZ, c0aqc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aqc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aqc.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppointmentProdInfoDTO(productId=");
        sb.append(this.LIZ);
        sb.append(", productName=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AQC() {
        this(null, null, null);
    }

    public C0AQC(String str, String str2, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
    }
}
