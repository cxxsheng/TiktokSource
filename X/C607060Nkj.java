package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607060Nkj {

    @SerializedName("title_text")
    public final String LIZ;

    @SerializedName("webcast_info")
    public final String LIZIZ;

    @SerializedName("audience_info")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607060Nkj)) {
            return false;
        }
        C607060Nkj c607060Nkj = (C607060Nkj) obj;
        return Intrinsics.areEqual(this.LIZ, c607060Nkj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607060Nkj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c607060Nkj.LIZJ);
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
        sb.append("WindowLiveHotLatestDTO(titleText=");
        sb.append(this.LIZ);
        sb.append(", webCastInfo=");
        sb.append(this.LIZIZ);
        sb.append(", audienceInfo=");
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

    public C607060Nkj() {
        this("", "", "");
    }

    public C607060Nkj(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
