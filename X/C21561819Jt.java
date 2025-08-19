package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21561819Jt {

    @SerializedName("success")
    public final Boolean LIZ;

    @SerializedName("code")
    public final Integer LIZIZ;

    @SerializedName("message")
    public final String LIZJ;

    @SerializedName("task_id")
    public final String LIZLLL;

    @SerializedName("req_id")
    public final String LJ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video LJFF;

    @SerializedName("video_type")
    public final String LJI;

    @SerializedName("cover_tsp")
    public final String LJII;

    @SerializedName("user_id")
    public final String LJIIIIZZ;

    @SerializedName("device_id")
    public final String LJIIIZ;

    @SerializedName(Constants.APP_ID)
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21561819Jt)) {
            return false;
        }
        C21561819Jt c21561819Jt = (C21561819Jt) obj;
        return Intrinsics.areEqual(this.LIZ, c21561819Jt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21561819Jt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21561819Jt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21561819Jt.LIZLLL) && Intrinsics.areEqual(this.LJ, c21561819Jt.LJ) && Intrinsics.areEqual(this.LJFF, c21561819Jt.LJFF) && Intrinsics.areEqual(this.LJI, c21561819Jt.LJI) && Intrinsics.areEqual(this.LJII, c21561819Jt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21561819Jt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21561819Jt.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21561819Jt.LJIIJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Video video = this.LJFF;
        int iHashCode6 = (iHashCode5 + (video == null ? 0 : video.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "AIGCConnectionData(success=" + this.LIZ + ", code=" + this.LIZIZ + ", message=" + this.LIZJ + ", taskId=" + this.LIZLLL + ", reqId=" + this.LJ + ", video=" + this.LJFF + ", videoType=" + this.LJI + ", coverTsp=" + this.LJII + ", userId=" + this.LJIIIIZZ + ", deviceId=" + this.LJIIIZ + ", appId=" + this.LJIIJ + ')';
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZ;
    }

    public final Video LJ() {
        return this.LJFF;
    }

    public C21561819Jt() {
        this(Boolean.FALSE, null, null, null, null, null, null, null, null, null, null);
    }

    public C21561819Jt(Boolean bool, Integer num, String str, String str2, String str3, Video video, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = video;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
    }
}
