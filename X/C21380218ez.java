package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21380218ez {

    @SerializedName("lottie_url")
    public final String LIZ;

    @SerializedName("fallback_img")
    public final String LIZIZ;

    @SerializedName("json_name")
    public final String LIZJ;

    @SerializedName("channel_name")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21380218ez)) {
            return false;
        }
        C21380218ez c21380218ez = (C21380218ez) obj;
        return Intrinsics.areEqual(this.LIZ, c21380218ez.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21380218ez.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21380218ez.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21380218ez.LIZLLL);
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
        sb.append("AtmosphereLottie(lottieUrl=");
        sb.append(this.LIZ);
        sb.append(", fallbackImg=");
        sb.append(this.LIZIZ);
        sb.append(", jsonName=");
        sb.append(this.LIZJ);
        sb.append(", channelName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C21380218ez() {
        this(null, null, null, null);
    }

    public C21380218ez(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
