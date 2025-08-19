package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.ImageInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21486418w7 {

    @SerializedName(alternate = {"id"}, value = "video_id")
    public final String LIZ;

    @SerializedName(alternate = {"group_id"}, value = "video_group_id")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LIZIZ;

    @SerializedName("video_model")
    public final String LIZJ;

    @SerializedName("effective_inspire_time")
    public final int LIZLLL;

    @SerializedName("effective_play_time")
    public final int LJ;

    @SerializedName("type")
    public final String LJFF;

    @SerializedName("duration")
    public final int LJI;

    @SerializedName("width")
    public final int LJII;

    @SerializedName("height")
    public final int LJIIIIZZ;

    @SerializedName("play_track_url_list")
    public final List<String> LJIIIZ;

    @SerializedName("playover_track_url_list")
    public final List<String> LJIIJ;

    @SerializedName("effective_play_track_url_list")
    public final List<String> LJIIJJI;

    @SerializedName("cover")
    public final ImageInfo LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21486418w7)) {
            return false;
        }
        C21486418w7 c21486418w7 = (C21486418w7) obj;
        return Intrinsics.areEqual(this.LIZ, c21486418w7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21486418w7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21486418w7.LIZJ) && this.LIZLLL == c21486418w7.LIZLLL && this.LJ == c21486418w7.LJ && Intrinsics.areEqual(this.LJFF, c21486418w7.LJFF) && this.LJI == c21486418w7.LJI && this.LJII == c21486418w7.LJII && this.LJIIIIZZ == c21486418w7.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c21486418w7.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21486418w7.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c21486418w7.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c21486418w7.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        List<String> list = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ImageInfo imageInfo = this.LJIIL;
        return iHashCode7 + (imageInfo != null ? imageInfo.hashCode() : 0);
    }

    public final String toString() {
        return "VideoInfo(videoId=" + this.LIZ + ", videoGroupId=" + this.LIZIZ + ", videoModel=" + this.LIZJ + ", inspireTime=" + this.LIZLLL + ", effectivePlayTime=" + this.LJ + ", videoType=" + this.LJFF + ", duration=" + this.LJI + ", width=" + this.LJII + ", height=" + this.LJIIIIZZ + ", playTrackUrl=" + this.LJIIIZ + ", playOverTrackUrl=" + this.LJIIJ + ", effectPlayTrackUrl=" + this.LJIIJJI + ", cover=" + this.LJIIL + ')';
    }

    public final ImageInfo LIZ() {
        return this.LJIIL;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final List<String> LIZJ() {
        return this.LJIIJJI;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final List<String> LJI() {
        return this.LJIIJ;
    }

    public final List<String> LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final String LJIIJJI() {
        return this.LJFF;
    }

    public final int LJIIL() {
        return this.LJII;
    }

    public C21486418w7() {
        this(null, null, null, 0, 0, null, 0, 0, 0, null, null, null, null);
    }

    public C21486418w7(String str, String str2, String str3, int i, int i2, String str4, int i3, int i4, int i5, List<String> list, List<String> list2, List<String> list3, ImageInfo imageInfo) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str4;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = list;
        this.LJIIJ = list2;
        this.LJIIJJI = list3;
        this.LJIIL = imageInfo;
    }
}
