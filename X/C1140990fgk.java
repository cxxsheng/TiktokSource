package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140990fgk {

    @SerializedName("activity_id")
    public final String LIZ;

    @SerializedName("resource_url")
    public final String LIZIZ;

    @SerializedName("resource_md5")
    public final String LIZJ;

    @SerializedName("split_frame_num")
    public final Integer LIZLLL;

    @SerializedName("start_time")
    public final Long LJ;

    @SerializedName("end_time")
    public final Long LJFF;

    @SerializedName("multi_schema")
    public final String LJI;

    @SerializedName("video_type")
    public final int LJII;

    @SerializedName("token")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140990fgk)) {
            return false;
        }
        C1140990fgk c1140990fgk = (C1140990fgk) obj;
        return Intrinsics.areEqual(this.LIZ, c1140990fgk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140990fgk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140990fgk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1140990fgk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1140990fgk.LJ) && Intrinsics.areEqual(this.LJFF, c1140990fgk.LJFF) && Intrinsics.areEqual(this.LJI, c1140990fgk.LJI) && this.LJII == c1140990fgk.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1140990fgk.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJII) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UniversalActivityVideoResource(activityId=");
        sb.append(this.LIZ);
        sb.append(", resourceUrl=");
        sb.append(this.LIZIZ);
        sb.append(", resourceMd5=");
        sb.append(this.LIZJ);
        sb.append(", splitFrameNum=");
        sb.append(this.LIZLLL);
        sb.append(", startTime=");
        sb.append(this.LJ);
        sb.append(", endTime=");
        sb.append(this.LJFF);
        sb.append(", multiSchema=");
        sb.append(this.LJI);
        sb.append(", videoType=");
        sb.append(this.LJII);
        sb.append(", token=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public final Long LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIIZZ() {
        return this.LJII;
    }

    public C1140990fgk() {
        this("", "", "", 0, 0L, 0L, "", 0, null);
    }

    public C1140990fgk(String str, String str2, String str3, Integer num, Long l, Long l2, String str4, int i, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = str4;
        this.LJII = i;
        this.LJIIIIZZ = str5;
    }
}
