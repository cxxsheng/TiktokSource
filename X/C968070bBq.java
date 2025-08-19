package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968070bBq {

    @SerializedName("videoId")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("avatar")
    public final String LIZJ;

    @SerializedName("deeplink")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968070bBq)) {
            return false;
        }
        C968070bBq c968070bBq = (C968070bBq) obj;
        return Intrinsics.areEqual(this.LIZ, c968070bBq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968070bBq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968070bBq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968070bBq.LIZLLL);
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
        sb.append("DonationData(videoId=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", avatar=");
        sb.append(this.LIZJ);
        sb.append(", deeplink=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968070bBq() {
        this(null, null, null, null);
    }

    public C968070bBq(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
