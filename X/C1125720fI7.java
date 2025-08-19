package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125720fI7 {

    @SerializedName("is_hit")
    public final boolean LIZ;

    @SerializedName("is_grey")
    public final boolean LIZIZ;

    @SerializedName("show_before_first_frame")
    public final boolean LIZJ;

    @SerializedName("default_pendant")
    public final C1125740fI9 LIZLLL;

    @SerializedName("just_show_in_count_page")
    public final boolean LJ;

    @SerializedName("show_in_pinch_mode")
    public final boolean LJFF;

    @SerializedName("count_page")
    public final List<String> LJI;

    @SerializedName("avoid_activity")
    public final List<String> LJII;

    @SerializedName("avoid_show_video")
    public final List<String> LJIIIIZZ;

    @SerializedName("avoid_count_video")
    public final List<String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125720fI7)) {
            return false;
        }
        C1125720fI7 c1125720fI7 = (C1125720fI7) obj;
        return this.LIZ == c1125720fI7.LIZ && this.LIZIZ == c1125720fI7.LIZIZ && this.LIZJ == c1125720fI7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1125720fI7.LIZLLL) && this.LJ == c1125720fI7.LJ && this.LJFF == c1125720fI7.LJFF && Intrinsics.areEqual(this.LJI, c1125720fI7.LJI) && Intrinsics.areEqual(this.LJII, c1125720fI7.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1125720fI7.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1125720fI7.LJIIIZ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C1125740fI9 c1125740fI9 = this.LIZLLL;
        int iHashCode = (((((i + (c1125740fI9 == null ? 0 : c1125740fI9.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<String> list = this.LJI;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJIIIZ;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public final List<String> LIZ() {
        return this.LJII;
    }

    public final List<String> LIZIZ() {
        return this.LJIIIZ;
    }

    public final List<String> LIZJ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZLLL() {
        return this.LJI;
    }

    public final C1125740fI9 LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    public final String toString() {
        try {
            String json = GsonUtil.toJson(this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.f2.big17", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public C1125720fI7() {
        this(false, false, false, null, true, false, CollectionsKt__CollectionsKt.arrayListOf("homepage.recommend", "homepage.follow", "homepage.familiar", "friend.null", "detail.null"), CollectionsKt__CollectionsKt.arrayListOf("BulletContainerActivity", "CrossPlatformActivityForLarkSso", "InteractiveActivity", "LoadingWebPageActivity", "MiniAppBulletContainerActivity", "NovelContainerActivity", "SearchSynthesisBulletActivity", "SimpleBulletContainerActivity", "H5AuthActivity", "PermissionsMgrActivity", "DyPayRooterActivity", "WebActivityForLarkSso", "NotificationClickedActivity", "H5OpenAuthActivity", "TTWebAuthorizeActivity", "MiraErrorBackupActivity", "MiraPluginListActivity", "MigrateDetectorActivity", "LynxActivity", "PermissionActivity", "XgWebAuthorizeActivity", "BDLynxActivity"), CollectionsKt__CollectionsKt.arrayListOf("leader_new", "live", "anti_addiction"), CollectionsKt__CollectionsKt.arrayListOf("multiImage", "interact", "recommend_user", "music_card", "questionnaire", "search_card", "nearby_card"));
    }

    public C1125720fI7(boolean z, boolean z2, boolean z3, C1125740fI9 c1125740fI9, boolean z4, boolean z5, List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = c1125740fI9;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = list;
        this.LJII = list2;
        this.LJIIIIZZ = list3;
        this.LJIIIZ = list4;
    }
}
