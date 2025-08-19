package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AM {

    @SerializedName("raw_data")
    public final String LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02AM)) {
            return false;
        }
        C02AM c02am = (C02AM) obj;
        return Intrinsics.areEqual(this.LIZ, c02am.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02am.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02am.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetShareInfoResponse(rawDataString=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C02AM() {
        this("", 0, "");
    }

    public C02AM(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
