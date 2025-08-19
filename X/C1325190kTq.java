package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325190kTq {

    @SerializedName("template_id")
    public final long LIZ;

    @SerializedName("author")
    public final User LIZIZ;

    @SerializedName("music")
    public final Music LIZJ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("desc")
    public final String LJFF;

    @SerializedName("template_url")
    public final String LJI;

    @SerializedName("fragment_count")
    public final int LJII;

    @SerializedName("usage_amount")
    public final long LJIIIIZZ;

    @SerializedName("play_amount")
    public final long LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJ;

    @SerializedName("is_collected")
    public boolean LJIIJJI;

    @SerializedName("sdk_version")
    public final String LJIIL;

    @SerializedName("item_type")
    public final int LJIILIIL;

    @SerializedName("md5")
    public final String LJIILJJIL;

    @SerializedName("deeplink_topic_id")
    public final String LJIILL;

    @SerializedName("free_paid_template")
    public final int LJIILLIIL;

    @SerializedName("paid_template_tips")
    public final String LJIIZILJ;

    @SerializedName("paid_template_tips_style")
    public final String LJIJ;

    @SerializedName("fragment_count_text")
    public final String LJIJI;

    @SerializedName("duration")
    public final long LJIJJ;

    @SerializedName("server_jump_lv_schema")
    public final String LJIJJLI;

    @SerializedName("prefetch_json")
    public final String LJIL;

    @SerializedName("download_url")
    public final String LJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1325190kTq)) {
            return false;
        }
        C1325190kTq c1325190kTq = (C1325190kTq) obj;
        return this.LIZ == c1325190kTq.LIZ && Intrinsics.areEqual(this.LIZIZ, c1325190kTq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1325190kTq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1325190kTq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1325190kTq.LJ) && Intrinsics.areEqual(this.LJFF, c1325190kTq.LJFF) && Intrinsics.areEqual(this.LJI, c1325190kTq.LJI) && this.LJII == c1325190kTq.LJII && this.LJIIIIZZ == c1325190kTq.LJIIIIZZ && this.LJIIIZ == c1325190kTq.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1325190kTq.LJIIJ) && this.LJIIJJI == c1325190kTq.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1325190kTq.LJIIL) && this.LJIILIIL == c1325190kTq.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1325190kTq.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1325190kTq.LJIILL) && this.LJIILLIIL == c1325190kTq.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1325190kTq.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1325190kTq.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1325190kTq.LJIJI) && this.LJIJJ == c1325190kTq.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c1325190kTq.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1325190kTq.LJIL) && Intrinsics.areEqual(this.LJJ, c1325190kTq.LJJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        User user = this.LIZIZ;
        int iHashCode = (i + (user == null ? 0 : user.hashCode())) * 31;
        Music music = this.LIZJ;
        int iHashCode2 = (iHashCode + (music == null ? 0 : music.hashCode())) * 31;
        Video video = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (video == null ? 0 : video.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJII) * 31;
        long j2 = this.LJIIIIZZ;
        int i2 = (iHashCode6 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIIZ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str4 = this.LJIIJ;
        int iHashCode7 = (((i3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        String str5 = this.LJIIL;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIILIIL) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILL;
        int iHashCode10 = (((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJIILLIIL) * 31;
        String str8 = this.LJIIZILJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIJ;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIJI;
        int iHashCode13 = str10 == null ? 0 : str10.hashCode();
        long j4 = this.LJIJJ;
        int i4 = (((iHashCode12 + iHashCode13) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        String str11 = this.LJIJJLI;
        int iHashCode14 = (i4 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIL;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJJ;
        return iHashCode15 + (str13 != null ? str13.hashCode() : 0);
    }

    public final String toString() {
        return "TemplateResponseItem(id=" + this.LIZ + ", author=" + this.LIZIZ + ", music=" + this.LIZJ + ", video=" + this.LIZLLL + ", title=" + this.LJ + ", description=" + this.LJFF + ", templateUrl=" + this.LJI + ", fragmentCount=" + this.LJII + ", usageAmount=" + this.LJIIIIZZ + ", playAmount=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ", isCollected=" + this.LJIIJJI + ", sdkVersion=" + this.LJIIL + ", itemType=" + this.LJIILIIL + ", md5=" + this.LJIILJJIL + ", deeplinkTopicId=" + this.LJIILL + ", freePaidTemplate=" + this.LJIILLIIL + ", paidTemplateTips=" + this.LJIIZILJ + ", paidTemplateTipsColor=" + this.LJIJ + ", fragmentCountText=" + this.LJIJI + ", duration=" + this.LJIJJ + ", serverJumpLvSchema=" + this.LJIJJLI + ", prefetchJson=" + this.LJIL + ", downloadUrl=" + this.LJJ + ')';
    }

    public final User LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJIILL;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJJ;
    }

    public final long LJ() {
        return this.LJIJJ;
    }

    public final String LJFF() {
        return this.LJIIJ;
    }

    public final int LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LJIJI;
    }

    public final int LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final long LJIIIZ() {
        return this.LIZ;
    }

    public final int LJIIJ() {
        return this.LJIILIIL;
    }

    public final String LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final Music LJIIL() {
        return this.LIZJ;
    }

    public final String LJIILIIL() {
        return this.LJIIZILJ;
    }

    public final String LJIILJJIL() {
        return this.LJIJ;
    }

    public final long LJIILL() {
        return this.LJIIIZ;
    }

    public final String LJIILLIIL() {
        return this.LJIL;
    }

    public final String LJIIZILJ() {
        return this.LJIIL;
    }

    public final String LJIJ() {
        return this.LJIJJLI;
    }

    public final String LJIJI() {
        return this.LJI;
    }

    public final String LJIJJ() {
        return this.LJ;
    }

    public final long LJIJJLI() {
        return this.LJIIIIZZ;
    }

    public final Video LJIL() {
        return this.LIZLLL;
    }

    public final boolean LJJ() {
        return this.LJIIJJI;
    }

    public C1325190kTq() {
        this(-1L, null, null, null, "not_set", "not_set", "not_set", 0, 0L, 0L, "not_set", false, "not_set", -1, "not_set", null, -1, null, null, null, 0L, null, null, null);
    }

    public final void LJJI(boolean z) {
        this.LJIIJJI = z;
    }

    public C1325190kTq(long j, User user, Music music, Video video, String str, String str2, String str3, int i, long j2, long j3, String str4, boolean z, String str5, int i2, String str6, String str7, int i3, String str8, String str9, String str10, long j4, String str11, String str12, String str13) {
        this.LIZ = j;
        this.LIZIZ = user;
        this.LIZJ = music;
        this.LIZLLL = video;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = i;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = j3;
        this.LJIIJ = str4;
        this.LJIIJJI = z;
        this.LJIIL = str5;
        this.LJIILIIL = i2;
        this.LJIILJJIL = str6;
        this.LJIILL = str7;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = str8;
        this.LJIJ = str9;
        this.LJIJI = str10;
        this.LJIJJ = j4;
        this.LJIJJLI = str11;
        this.LJIL = str12;
        this.LJJ = str13;
    }
}
