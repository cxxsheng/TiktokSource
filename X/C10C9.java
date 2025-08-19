package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10C9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10C9 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("cover_url")
    public final String LIZIZ;

    @SerializedName("start_time")
    public final String LIZJ;

    @SerializedName("end_time")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("id")
    public final String LJFF;

    @SerializedName("label")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10C9)) {
            return false;
        }
        C10C9 c10c9 = (C10C9) obj;
        return Intrinsics.areEqual(this.LIZ, c10c9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10c9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10c9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10c9.LIZLLL) && Intrinsics.areEqual(this.LJ, c10c9.LJ) && Intrinsics.areEqual(this.LJFF, c10c9.LJFF) && this.LJI == c10c9.LJI;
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
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerInfo(title=");
        sb.append(this.LIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", id=");
        sb.append(this.LJFF);
        sb.append(", label=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C10C9() {
        this(null, null, null, null, null, null, 0);
    }

    public C10C9(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
    }
}
