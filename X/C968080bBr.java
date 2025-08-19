package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968080bBr {

    @SerializedName("coverAddress")
    public final String LIZ;

    @SerializedName("videoDesc")
    public final String LIZIZ;

    @SerializedName("videoId")
    public final String LIZJ;

    @SerializedName("authorAvatar")
    public final String LIZLLL;

    @SerializedName("authorName")
    public final String LJ;

    @SerializedName("deeplink")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968080bBr)) {
            return false;
        }
        C968080bBr c968080bBr = (C968080bBr) obj;
        return Intrinsics.areEqual(this.LIZ, c968080bBr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968080bBr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968080bBr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968080bBr.LIZLLL) && Intrinsics.areEqual(this.LJ, c968080bBr.LJ) && Intrinsics.areEqual(this.LJFF, c968080bBr.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DonationData(coverAddress=");
        sb.append(this.LIZ);
        sb.append(", videoDesc=");
        sb.append(this.LIZIZ);
        sb.append(", videoId=");
        sb.append(this.LIZJ);
        sb.append(", authorAvatar=");
        sb.append(this.LIZLLL);
        sb.append(", authorName=");
        sb.append(this.LJ);
        sb.append(", deeplink=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968080bBr() {
        this(null, null, null, null, null, null);
    }

    public C968080bBr(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
