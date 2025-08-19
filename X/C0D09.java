package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D09, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D09 {

    @SerializedName("track_extra")
    public final String LIZ;

    @SerializedName("origin_type")
    public final String LIZIZ;

    @SerializedName("origin_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D09)) {
            return false;
        }
        C0D09 c0d09 = (C0D09) obj;
        return Intrinsics.areEqual(this.LIZ, c0d09.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d09.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d09.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddCartParam(trackExtra=");
        sb.append(this.LIZ);
        sb.append(", originType=");
        sb.append(this.LIZIZ);
        sb.append(", originId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D09() {
        this(null, null, null);
    }

    public C0D09(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
