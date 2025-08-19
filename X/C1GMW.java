package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMW {

    @SerializedName("start_color")
    public final String LIZ;

    @SerializedName("center_color")
    public final String LIZIZ;

    @SerializedName("end_color")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMW)) {
            return false;
        }
        C1GMW c1gmw = (C1GMW) obj;
        return Intrinsics.areEqual(this.LIZ, c1gmw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gmw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gmw.LIZJ);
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
        sb.append("ProductRewardGradientBg(startColor=");
        sb.append(this.LIZ);
        sb.append(", centerColor=");
        sb.append(this.LIZIZ);
        sb.append(", endColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1GMW() {
        this(null, null, null);
    }

    public C1GMW(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
