package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20352114dY {

    @SerializedName("unread_mention")
    public final long LIZ;

    @SerializedName("unread_share")
    public final long LIZIZ;

    @SerializedName("relation_social_new_spread")
    public final long LIZJ;

    @SerializedName("relation_social_spread")
    public final long LIZLLL;

    @SerializedName("relation_labels_dynamic")
    public final long LJ;

    @SerializedName("relation_your_schoolmate")
    public final long LJFF;

    @SerializedName("ecommerce_label")
    public final long LJI;

    @SerializedName("relation_star_comment")
    public final long LJII;

    @SerializedName("recommend_to_friend")
    public final long LJIIIIZZ;

    @SerializedName("related_collects_info")
    public final long LJIIIZ;

    @SerializedName("addic_data")
    public final long LJIIJ;

    @SerializedName("dislike_label")
    public final long LJIIJJI;

    @SerializedName("watch_later_info")
    public final long LJIIL;

    @SerializedName("relation_collect_unread")
    public final long LJIILIIL;

    @SerializedName("relation_collect_recommend")
    public final long LJIILJJIL;

    @SerializedName("video_labels")
    public final long LJIILL;

    @SerializedName("relation_privacy")
    public final long LJIILLIIL;

    @SerializedName("relation_school_circle")
    public final long LJIIZILJ;

    @SerializedName("cooperation_info")
    public final long LJIJ;

    @SerializedName("relation_latest_update")
    public final long LJIJI;

    @SerializedName("relation_hot_video")
    public final long LJIJJ;

    @SerializedName("origin_ad_info")
    public final long LJIJJLI;

    @SerializedName("recommend_follow_reason")
    public final long LJIL;

    @SerializedName("digg_users")
    public final long LJJ;

    @SerializedName("video_labels_duoshan")
    public final long LJJI;

    @SerializedName("relation_label_default")
    public final long LJJIFFI;

    @SerializedName("default")
    public final long LJJII;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Long.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL), Long.valueOf(this.LJIILIIL), Long.valueOf(this.LJIILJJIL), Long.valueOf(this.LJIILL), Long.valueOf(this.LJIILLIIL), Long.valueOf(this.LJIIZILJ), Long.valueOf(this.LJIJ), Long.valueOf(this.LJIJI), Long.valueOf(this.LJIJJ), Long.valueOf(this.LJIJJLI), Long.valueOf(this.LJIL), Long.valueOf(this.LJJ), Long.valueOf(this.LJJI), Long.valueOf(this.LJJIFFI), Long.valueOf(this.LJJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20352114dY) {
            return CheckNpe.checkEqual(((C20352114dY) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StaticPriorityDict:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LJIIJ;
    }

    public final long LIZIZ() {
        return this.LJJ;
    }

    public final long LIZJ() {
        return this.LJIIJJI;
    }

    public final long LJ() {
        return this.LJIL;
    }

    public final long LJFF() {
        return this.LJIJJ;
    }

    public final long LJI() {
        return this.LJJIFFI;
    }

    public final long LJII() {
        return this.LJIJI;
    }

    public final long LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final long LJIIIZ() {
        return this.LIZLLL;
    }

    public final long LJIIJ() {
        return this.LJFF;
    }

    public final long LJIIJJI() {
        return this.LIZIZ;
    }

    public final long LJIIL() {
        return this.LJIILL;
    }

    public final long LJIILIIL() {
        return this.LJJI;
    }

    public C20352114dY() {
        this(1401L, 1406L, 3401L, 3406L, 3411L, 3421L, 3426L, 3431L, 5401L, 5406L, 5411L, 5416L, 7401L, 7406L, 7406L, 9401L, 9406L, 9411L, 9421L, 9426L, 9431L, 9436L, 2500L, 11401L, 11406L, 11411L, 100000L);
    }

    public C20352114dY(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = j7;
        this.LJII = j8;
        this.LJIIIIZZ = j9;
        this.LJIIIZ = j10;
        this.LJIIJ = j11;
        this.LJIIJJI = j12;
        this.LJIIL = j13;
        this.LJIILIIL = j14;
        this.LJIILJJIL = j15;
        this.LJIILL = j16;
        this.LJIILLIIL = j17;
        this.LJIIZILJ = j18;
        this.LJIJ = j19;
        this.LJIJI = j20;
        this.LJIJJ = j21;
        this.LJIJJLI = j22;
        this.LJIL = j23;
        this.LJJ = j24;
        this.LJJI = j25;
        this.LJJIFFI = j26;
        this.LJJII = j27;
    }
}
