package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383121IAp {

    @SerializedName("large")
    public final String LIZ;

    @SerializedName("middle")
    public final String LIZIZ;

    @SerializedName("small")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2383121IAp)) {
            return false;
        }
        C2383121IAp c2383121IAp = (C2383121IAp) obj;
        return Intrinsics.areEqual(this.LIZ, c2383121IAp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2383121IAp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2383121IAp.LIZJ);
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
        sb.append("GuideText(large=");
        sb.append(this.LIZ);
        sb.append(", middle=");
        sb.append(this.LIZIZ);
        sb.append(", small=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C2383121IAp() {
        this("点击搜索图片", "点击搜图片", "点击搜图");
    }

    public C2383121IAp(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
