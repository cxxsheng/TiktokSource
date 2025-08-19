package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Y0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03Y0 {

    @SerializedName("msg")
    public final String LIZ;

    @SerializedName("code")
    public final String LIZIZ;

    @SerializedName("data")
    public final C03BH LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03Y0)) {
            return false;
        }
        C03Y0 c03y0 = (C03Y0) obj;
        return Intrinsics.areEqual(this.LIZ, c03y0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03y0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03y0.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C03BH c03bh = this.LIZJ;
        return iHashCode2 + (c03bh != null ? c03bh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeelGoodResponse(msg=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03Y0() {
        this(null, null, null);
    }

    public C03Y0(String str, String str2, C03BH c03bh) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c03bh;
    }
}
