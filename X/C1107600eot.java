package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107600eot {

    @SerializedName("pendant_id")
    public final String LIZ;

    @SerializedName("priority_level")
    public final int LIZIZ;

    @SerializedName("retry_occasion")
    public final ArrayList<String> LIZJ;

    @SerializedName("daily_close_time")
    public final int LIZLLL;

    @SerializedName("total_close_time")
    public final int LJ;

    @SerializedName("show_stime")
    public final long LJFF;

    @SerializedName("show_etime")
    public final long LJI;

    @SerializedName("timer_stime")
    public final long LJII;

    @SerializedName("timer_etime")
    public final long LJIIIIZZ;

    @SerializedName("timer_style")
    public final String LJIIIZ;

    @SerializedName("resource_url")
    public final ArrayList<String> LJIIJ;

    @SerializedName("resource_md5")
    public final String LJIIJJI;

    @SerializedName("resource_split_frame")
    public final ArrayList<Integer> LJIIL;

    @SerializedName("multi_schema")
    public final String LJIILIIL;

    @SerializedName("fold_and_exit_conf")
    public final C1108510eqM LJIILJJIL;

    @SerializedName("resource_fold_md5")
    public final String LJIILL;

    @SerializedName("resource_fold_uri")
    public final String LJIILLIIL;

    @SerializedName("resource_fold_url")
    public final ArrayList<String> LJIIZILJ;

    @SerializedName("edge_conf")
    public final C0CZE LJIJ;

    @SerializedName("count_down_rule")
    public final C1104420ejl LJIJI;

    @SerializedName("task_progress_ab_test")
    public final C966090b8e LJIJJ;

    @SerializedName("resource_edge_md5")
    public final String LJIJJLI;

    @SerializedName("resource_edge_url")
    public final ArrayList<String> LJIL;

    @SerializedName("scroll_video_count")
    public final int LJJ;

    @SerializedName("f_version")
    public final String LJJI;

    @SerializedName("del_conf")
    public final C1107680ep1 LJJIFFI;

    @SerializedName("client_bubble_conf")
    public final C0CY3 LJJII;
    public final boolean LJJIII;
    public String LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;

    @SerializedName("is_first_lost_version_pendant")
    public final Boolean LJJIIZI;

    @SerializedName("is_grey")
    public final Boolean LJJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107600eot)) {
            return false;
        }
        C1107600eot c1107600eot = (C1107600eot) obj;
        return Intrinsics.areEqual(this.LIZ, c1107600eot.LIZ) && this.LIZIZ == c1107600eot.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1107600eot.LIZJ) && this.LIZLLL == c1107600eot.LIZLLL && this.LJ == c1107600eot.LJ && this.LJFF == c1107600eot.LJFF && this.LJI == c1107600eot.LJI && this.LJII == c1107600eot.LJII && this.LJIIIIZZ == c1107600eot.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1107600eot.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1107600eot.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1107600eot.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1107600eot.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1107600eot.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1107600eot.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1107600eot.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1107600eot.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1107600eot.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1107600eot.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1107600eot.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1107600eot.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1107600eot.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1107600eot.LJIL) && this.LJJ == c1107600eot.LJJ && Intrinsics.areEqual(this.LJJI, c1107600eot.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c1107600eot.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c1107600eot.LJJII) && this.LJJIII == c1107600eot.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c1107600eot.LJJIIJ) && this.LJJIIJZLJL == c1107600eot.LJJIIJZLJL && this.LJJIIZ == c1107600eot.LJJIIZ && Intrinsics.areEqual(this.LJJIIZI, c1107600eot.LJJIIZI) && Intrinsics.areEqual(this.LJJIJ, c1107600eot.LJJIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJII;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIIZZ;
        int iHashCode2 = (((((((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31;
        C1108510eqM c1108510eqM = this.LJIILJJIL;
        int iHashCode3 = (((((((iHashCode2 + (c1108510eqM == null ? 0 : c1108510eqM.hashCode())) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ.hashCode()) * 31;
        C0CZE c0cze = this.LJIJ;
        int iHashCode4 = (iHashCode3 + (c0cze == null ? 0 : c0cze.hashCode())) * 31;
        C1104420ejl c1104420ejl = this.LJIJI;
        int iHashCode5 = (iHashCode4 + (c1104420ejl == null ? 0 : c1104420ejl.hashCode())) * 31;
        C966090b8e c966090b8e = this.LJIJJ;
        int iHashCode6 = (((((((((iHashCode5 + (c966090b8e == null ? 0 : c966090b8e.hashCode())) * 31) + this.LJIJJLI.hashCode()) * 31) + this.LJIL.hashCode()) * 31) + this.LJJ) * 31) + this.LJJI.hashCode()) * 31;
        C1107680ep1 c1107680ep1 = this.LJJIFFI;
        int iHashCode7 = (iHashCode6 + (c1107680ep1 == null ? 0 : c1107680ep1.hashCode())) * 31;
        C0CY3 c0cy3 = this.LJJII;
        int iHashCode8 = (((iHashCode7 + (c0cy3 == null ? 0 : c0cy3.hashCode())) * 31) + (this.LJJIII ? 1231 : 1237)) * 31;
        String str = this.LJJIIJ;
        int iHashCode9 = (((((iHashCode8 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJJIIJZLJL ? 1231 : 1237)) * 31) + (this.LJJIIZ ? 1231 : 1237)) * 31;
        Boolean bool = this.LJJIIZI;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJJIJ;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final C1107680ep1 LIZIZ() {
        return this.LJJIFFI;
    }

    public final C0CZE LIZJ() {
        return this.LJIJ;
    }

    public final String LIZLLL() {
        return this.LJIJJLI;
    }

    public final ArrayList<String> LJ() {
        return this.LJIL;
    }

    public final String LJFF() {
        return this.LJIILIIL;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final ArrayList<Integer> LJIIIZ() {
        return this.LJIIL;
    }

    public final ArrayList<String> LJIIJ() {
        return this.LJIIJ;
    }

    public final ArrayList<String> LJIIJJI() {
        return this.LIZJ;
    }

    public final int LJIIL() {
        return this.LJJ;
    }

    public final long LJIILIIL() {
        return this.LJI;
    }

    public final long LJIILJJIL() {
        return this.LJFF;
    }

    public final C966090b8e LJIILL() {
        return this.LJIJJ;
    }

    public final long LJIILLIIL() {
        return this.LJIIIIZZ;
    }

    public final long LJIIZILJ() {
        return this.LJII;
    }

    public final String LJIJ() {
        return this.LJIIIZ;
    }

    public final int LJIJI() {
        return this.LJ;
    }

    public final C1104420ejl LJIJJ() {
        return this.LJIJI;
    }

    public final Boolean LJIJJLI() {
        return this.LJJIIZI;
    }

    public final Boolean LJIL() {
        return this.LJJIJ;
    }

    public final String toString() {
        try {
            String json = GsonUtil.toJson(this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.f2.coi16", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public C1107600eot() {
        this("", 1, new ArrayList(), 0, 0, 0L, 0L, 0L, 0L, "", new ArrayList(), "", new ArrayList(), "", null, "", "", new ArrayList(), null, new C1104420ejl(new C1104410ejk(null, CollectionsKt__CollectionsKt.arrayListOf("recommend", "nearby", "study", "follow", "friend_moment"), null), new C1104410ejk(CollectionsKt__CollectionsKt.arrayListOf("interact", "all_ad", "leader", "gov", "landscape", "story", "multiImage", "playlet", "longVideo", "anti_addiction"), null, new C1104450ejo(true, false)), null, null), null, "", new ArrayList(), 0, "", new C1107680ep1(1, new C1107720ep5("确认删除金币挂件吗", "删除挂件后，看视频将无法获得金币", new C0UUG("删除"), new C0UUG("暂不删除")), new C0CZC("看视频,赚金币", "已开启", 3), null, null), null, false, null, false, false, Boolean.FALSE, null);
    }

    public C1107600eot(String pendantId, int i, ArrayList<String> retryOccasion, int i2, int i3, long j, long j2, long j3, long j4, String timerStyle, ArrayList<String> resourceUrl, String resourceMd5, ArrayList<Integer> resourceSplitFrame, String multiSchema, C1108510eqM c1108510eqM, String resourceFoldMd5, String resourceFoldUri, ArrayList<String> resourceFoldUrl, C0CZE c0cze, C1104420ejl c1104420ejl, C966090b8e c966090b8e, String edgeResourceFoldMd5, ArrayList<String> edgeResourceFoldUrl, int i4, String pendantVersion, C1107680ep1 c1107680ep1, C0CY3 c0cy3, boolean z, String str, boolean z2, boolean z3, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(pendantId, "pendantId");
        Intrinsics.checkNotNullParameter(retryOccasion, "retryOccasion");
        Intrinsics.checkNotNullParameter(timerStyle, "timerStyle");
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        Intrinsics.checkNotNullParameter(resourceMd5, "resourceMd5");
        Intrinsics.checkNotNullParameter(resourceSplitFrame, "resourceSplitFrame");
        Intrinsics.checkNotNullParameter(multiSchema, "multiSchema");
        Intrinsics.checkNotNullParameter(resourceFoldMd5, "resourceFoldMd5");
        Intrinsics.checkNotNullParameter(resourceFoldUri, "resourceFoldUri");
        Intrinsics.checkNotNullParameter(resourceFoldUrl, "resourceFoldUrl");
        Intrinsics.checkNotNullParameter(edgeResourceFoldMd5, "edgeResourceFoldMd5");
        Intrinsics.checkNotNullParameter(edgeResourceFoldUrl, "edgeResourceFoldUrl");
        Intrinsics.checkNotNullParameter(pendantVersion, "pendantVersion");
        this.LIZ = pendantId;
        this.LIZIZ = i;
        this.LIZJ = retryOccasion;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = j3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = timerStyle;
        this.LJIIJ = resourceUrl;
        this.LJIIJJI = resourceMd5;
        this.LJIIL = resourceSplitFrame;
        this.LJIILIIL = multiSchema;
        this.LJIILJJIL = c1108510eqM;
        this.LJIILL = resourceFoldMd5;
        this.LJIILLIIL = resourceFoldUri;
        this.LJIIZILJ = resourceFoldUrl;
        this.LJIJ = c0cze;
        this.LJIJI = c1104420ejl;
        this.LJIJJ = c966090b8e;
        this.LJIJJLI = edgeResourceFoldMd5;
        this.LJIL = edgeResourceFoldUrl;
        this.LJJ = i4;
        this.LJJI = pendantVersion;
        this.LJJIFFI = c1107680ep1;
        this.LJJII = c0cy3;
        this.LJJIII = z;
        this.LJJIIJ = str;
        this.LJJIIJZLJL = z2;
        this.LJJIIZ = z3;
        this.LJJIIZI = bool;
        this.LJJIJ = bool2;
    }
}
