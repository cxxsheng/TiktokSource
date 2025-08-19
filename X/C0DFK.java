package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFK {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("video_id")
    public final String LIZIZ;

    @SerializedName("action")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DFK)) {
            return false;
        }
        C0DFK c0dfk = (C0DFK) obj;
        return Intrinsics.areEqual(this.LIZ, c0dfk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dfk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dfk.LIZJ);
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
        sb.append("PitayaGoodPriceModel(productId=");
        sb.append(this.LIZ);
        sb.append(", videoId=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0DFK() {
        this(null, null, null);
    }

    public C0DFK(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
