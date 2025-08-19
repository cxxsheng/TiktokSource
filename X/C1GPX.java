package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPX {

    @SerializedName("reward_amount")
    public final Integer LIZ;

    @SerializedName("reward_type")
    public final String LIZIZ;

    @SerializedName("toast_content")
    public final String LIZJ;

    @SerializedName("activity_name")
    public final String LIZLLL;

    @SerializedName("share_scene")
    public final String LJ;

    @SerializedName("diversion")
    public final String LJFF;

    @SerializedName("img_diversion")
    public final String LJI;

    @SerializedName("status")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GPX)) {
            return false;
        }
        C1GPX c1gpx = (C1GPX) obj;
        return Intrinsics.areEqual(this.LIZ, c1gpx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gpx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1gpx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1gpx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1gpx.LJ) && Intrinsics.areEqual(this.LJFF, c1gpx.LJFF) && Intrinsics.areEqual(this.LJI, c1gpx.LJI) && Intrinsics.areEqual(this.LJII, c1gpx.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.LJII;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFissionInviteResponse(rewardAmount=");
        sb.append(this.LIZ);
        sb.append(", rewardType=");
        sb.append(this.LIZIZ);
        sb.append(", toastContent=");
        sb.append(this.LIZJ);
        sb.append(", activityName=");
        sb.append(this.LIZLLL);
        sb.append(", shareScene=");
        sb.append(this.LJ);
        sb.append(", diversion=");
        sb.append(this.LJFF);
        sb.append(", imgDiversion=");
        sb.append(this.LJI);
        sb.append(", status=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C1GPX(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = num2;
    }
}
