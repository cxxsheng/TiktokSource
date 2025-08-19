package X;

import android.os.Bundle;
import com.bytedance.android.gamecp.base.gamedetail.ShowType;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619511ig implements InterfaceC19618611iX {
    public static Bundle LJJZ;
    public static C19619511ig LJJZZI;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final Map<String, Object> LJIIZILJ;
    public final GameStageType LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final int LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final Integer LJJII;
    public final String LJJIII;
    public final String LJJIIJ;
    public final String LJJIIJZLJL;
    public final String LJJIIZ;
    public final String LJJIIZI;
    public final String LJJIJ;
    public final boolean LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final String LJJIJLIJ;
    public final String LJJIL;
    public final ShowType LJJIZ;
    public String LJJJ;
    public final String LJJJI;
    public final String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public String LJJJJLL;
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public boolean LJJLIIJ;
    public String LJJLIL;
    public C19546011Sl LJJLJ;
    public C19633411kv LJJLJLI;
    public String LJJLL;

    public C19619511ig() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619511ig)) {
            return false;
        }
        C19619511ig c19619511ig = (C19619511ig) obj;
        return Intrinsics.areEqual(this.LIZ, c19619511ig.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19619511ig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619511ig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19619511ig.LIZLLL) && Intrinsics.areEqual(this.LJ, c19619511ig.LJ) && Intrinsics.areEqual(this.LJFF, c19619511ig.LJFF) && Intrinsics.areEqual(this.LJI, c19619511ig.LJI) && this.LJII == c19619511ig.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c19619511ig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19619511ig.LJIIIZ) && this.LJIIJ == c19619511ig.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c19619511ig.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19619511ig.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19619511ig.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19619511ig.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c19619511ig.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c19619511ig.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c19619511ig.LJIIZILJ) && this.LJIJ == c19619511ig.LJIJ && Intrinsics.areEqual(this.LJIJI, c19619511ig.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c19619511ig.LJIJJ) && this.LJIJJLI == c19619511ig.LJIJJLI && Intrinsics.areEqual(this.LJIL, c19619511ig.LJIL) && Intrinsics.areEqual(this.LJJ, c19619511ig.LJJ) && Intrinsics.areEqual(this.LJJI, c19619511ig.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c19619511ig.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c19619511ig.LJJII) && Intrinsics.areEqual(this.LJJIII, c19619511ig.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c19619511ig.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c19619511ig.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c19619511ig.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c19619511ig.LJJIIZI) && Intrinsics.areEqual(this.LJJIJ, c19619511ig.LJJIJ) && this.LJJIJIIJI == c19619511ig.LJJIJIIJI && Intrinsics.areEqual(this.LJJIJIIJIL, c19619511ig.LJJIJIIJIL) && this.LJJIJIL == c19619511ig.LJJIJIL && this.LJJIJL == c19619511ig.LJJIJL && Intrinsics.areEqual(this.LJJIJLIJ, c19619511ig.LJJIJLIJ) && Intrinsics.areEqual(this.LJJIL, c19619511ig.LJJIL) && this.LJJIZ == c19619511ig.LJJIZ;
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = str7 == null ? 0 : str7.hashCode();
        long j = this.LJII;
        int i = (((iHashCode6 + iHashCode7) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (i + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode9 = (((((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31;
        String str10 = this.LJIIL;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31;
        String str11 = this.LJIILJJIL;
        int iHashCode11 = (((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.LJIILL.hashCode()) * 31;
        String str12 = this.LJIILLIIL;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Map<String, Object> map = this.LJIIZILJ;
        int iHashCode13 = (((iHashCode12 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIJ.hashCode()) * 31;
        String str13 = this.LJIJI;
        int iHashCode14 = (((((((((((((iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI) * 31) + this.LJIL.hashCode()) * 31) + this.LJJ.hashCode()) * 31) + this.LJJI.hashCode()) * 31) + this.LJJIFFI.hashCode()) * 31;
        Integer num = this.LJJII;
        int iHashCode15 = (((((((iHashCode14 + (num == null ? 0 : num.hashCode())) * 31) + this.LJJIII.hashCode()) * 31) + this.LJJIIJ.hashCode()) * 31) + this.LJJIIJZLJL.hashCode()) * 31;
        String str14 = this.LJJIIZ;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJJIIZI;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.LJJIJ;
        int iHashCode18 = (((iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31) + (this.LJJIJIIJI ? 1231 : 1237)) * 31;
        String str17 = this.LJJIJIIJIL;
        int iHashCode19 = (((((iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31) + (this.LJJIJIL ? 1231 : 1237)) * 31) + (this.LJJIJL ? 1231 : 1237)) * 31;
        String str18 = this.LJJIJLIJ;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.LJJIL;
        return ((iHashCode20 + (str19 != null ? str19.hashCode() : 0)) * 31) + this.LJJIZ.hashCode();
    }

    public final String toString() {
        return "GameDetailLaunchParams(gameId=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", gameAdType=" + this.LIZJ + ", anchorId=" + this.LIZLLL + ", roomId=" + this.LJ + ", categoryId=" + this.LJFF + ", h5ReportParams=" + this.LJI + ", startTime=" + this.LJII + ", couponType=" + this.LJIIIIZZ + ", startPage=" + this.LJIIIZ + ", promoteScene=" + this.LJIIJ + ", promoteId=" + this.LJIIJJI + ", videoId=" + this.LJIIL + ", defaultTabId=" + this.LJIILIIL + ", tabControlMsg=" + this.LJIILJJIL + ", lynxTabIndex=" + this.LJIILL + ", h5OpenParams=" + this.LJIILLIIL + ", trackRoute=" + this.LJIIZILJ + ", gameStage=" + this.LJIJ + ", gameAdShowType=" + this.LJIJI + ", attributionId=" + this.LJIJJ + ", bizType=" + this.LJIJJLI + ", bizId=" + this.LJIL + ", isFullscreen=" + this.LJJ + ", canHalfscreen=" + this.LJJI + ", useBackIcon=" + this.LJJIFFI + ", bizMode=" + this.LJJII + ", isTwoPartReserve=" + this.LJJIII + ", isRsvp=" + this.LJJIIJ + ", reserveId=" + this.LJJIIJZLJL + ", promoteInstanceId=" + this.LJJIIZ + ", reportParams=" + this.LJJIIZI + ", fmpTrackId=" + this.LJJIJ + ", isPreview=" + this.LJJIJIIJI + ", preloadLynxCardIds=" + this.LJJIJIIJIL + ", supportUserTransfer=" + this.LJJIJIL + ", isEnableCacheData=" + this.LJJIJL + ", cacheDataPrefixCacheKey=" + this.LJJIJLIJ + ", gameAirCompressExtra=" + this.LJJIL + ", showType=" + this.LJJIZ + ')';
    }

    public final boolean LIZJ() {
        return Intrinsics.areEqual(this.LJJ, ProfileManager.VERSION);
    }

    public final boolean LIZLLL() {
        if (Intrinsics.areEqual(this.LJJ, ProfileManager.VERSION) && !Intrinsics.areEqual(this.LJJI, ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final void LJ(String str, String str2) {
        switch (str.hashCode()) {
            case -1833239986:
                if (str.equals("promote_scene_sub")) {
                    this.LJJLIIIJILLIZJL = str2;
                    break;
                }
                break;
            case -1776744766:
                if (str.equals("ad_source_type")) {
                    this.LJJLIIIJJIZ = str2;
                    break;
                }
                break;
            case -1544229244:
                if (str.equals("anchor_type")) {
                    this.LJJJZ = str2;
                    break;
                }
                break;
            case -1492741816:
                if (str.equals("original_system_origin")) {
                    this.LJJLIIIJLJLI = str2;
                    break;
                }
                break;
            case -1358292395:
                if (str.equals("ad_value")) {
                    this.LJJL = str2;
                    break;
                }
                break;
            case -1337282371:
                if (str.equals("enter_directly")) {
                    this.LJJJJLI = str2;
                    break;
                }
                break;
            case -1191777496:
                if (str.equals("if_dou")) {
                    this.LJJLIIIJLLLLLLLZ = str2;
                    break;
                }
                break;
            case -1179774949:
                if (str.equals("is_ads")) {
                    this.LJJLIIIJ = str2;
                    break;
                }
                break;
            case -1097344819:
                if (str.equals("log_pb")) {
                    this.LJJJJ = str2;
                    break;
                }
                break;
            case -685906904:
                if (str.equals("enter_method")) {
                    this.LJJJJI = str2;
                    break;
                }
                break;
            case -374437419:
                if (str.equals("ad_plan_id")) {
                    this.LJJLI = str2;
                    break;
                }
                break;
            case -284506937:
                if (str.equals("game_promote_entrance_from")) {
                    this.LJJJJIZL = str2;
                    break;
                }
                break;
            case -230488906:
                if (str.equals("launch_from")) {
                    this.LJJJJJL = str2;
                    break;
                }
                break;
            case -41830683:
                if (str.equals("anchor_id")) {
                    this.LJJJLZIJ = str2;
                    break;
                }
                break;
            case 92655287:
                if (str.equals("ad_id")) {
                    this.LJJLIIIJJI = str2;
                    break;
                }
                break;
            case 109254796:
                if (str.equals(Scene.SCENE_SERVICE)) {
                    this.LJJJJLL = str2;
                    break;
                }
                break;
            case 506361563:
                if (str.equals("group_id")) {
                    this.LJJJLIIL = str2;
                    break;
                }
                break;
            case 666062531:
                if (str.equals("stock_type")) {
                    this.LJJLIIIJL = str2;
                    break;
                }
                break;
            case 905980611:
                if (str.equals("is_from_ad")) {
                    this.LJJLIIIIJ = str2;
                    break;
                }
                break;
            case 939008127:
                if (str.equals("is_other_channel")) {
                    this.LJJJJZ = str2;
                    break;
                }
                break;
            case 972855941:
                if (str.equals("official_enter_from")) {
                    this.LJJJJJ = str2;
                    break;
                }
                break;
            case 1122864697:
                if (str.equals("ad_log_extra")) {
                    this.LJJJJZI = str2;
                    break;
                }
                break;
            case 1475600463:
                if (str.equals("author_id")) {
                    this.LJJJLL = str2;
                    break;
                }
                break;
            case 1901043637:
                if (str.equals("location")) {
                    this.LJJJJL = str2;
                    break;
                }
                break;
        }
    }

    public C19619511ig(String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, String str8, int i, String promoteId, String str9, String defaultTabId, String str10, String lynxTabIndex, Map map, GameStageType gameStage, String str11, String attributionId, int i2, String bizId, String isFullscreen, String canHalfscreen, String useBackIcon, Integer num, String isTwoPartReserve, String isRsvp, String reserveId, String str12, String str13, String str14, boolean z, String str15, boolean z2, boolean z3, String str16, String str17, ShowType showType) {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(promoteId, "promoteId");
        Intrinsics.checkNotNullParameter(defaultTabId, "defaultTabId");
        Intrinsics.checkNotNullParameter(lynxTabIndex, "lynxTabIndex");
        Intrinsics.checkNotNullParameter(gameStage, "gameStage");
        Intrinsics.checkNotNullParameter(attributionId, "attributionId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(isFullscreen, "isFullscreen");
        Intrinsics.checkNotNullParameter(canHalfscreen, "canHalfscreen");
        Intrinsics.checkNotNullParameter(useBackIcon, "useBackIcon");
        Intrinsics.checkNotNullParameter(isTwoPartReserve, "isTwoPartReserve");
        Intrinsics.checkNotNullParameter(isRsvp, "isRsvp");
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        Intrinsics.checkNotNullParameter(showType, "showType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = null;
        this.LJI = str6;
        this.LJII = j;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = i;
        this.LJIIJJI = promoteId;
        this.LJIIL = str9;
        this.LJIILIIL = defaultTabId;
        this.LJIILJJIL = str10;
        this.LJIILL = lynxTabIndex;
        this.LJIILLIIL = "{}";
        this.LJIIZILJ = map;
        this.LJIJ = gameStage;
        this.LJIJI = str11;
        this.LJIJJ = attributionId;
        this.LJIJJLI = i2;
        this.LJIL = bizId;
        this.LJJ = isFullscreen;
        this.LJJI = canHalfscreen;
        this.LJJIFFI = useBackIcon;
        this.LJJII = num;
        this.LJJIII = isTwoPartReserve;
        this.LJJIIJ = isRsvp;
        this.LJJIIJZLJL = reserveId;
        this.LJJIIZ = str12;
        this.LJJIIZI = str13;
        this.LJJIJ = str14;
        this.LJJIJIIJI = z;
        this.LJJIJIIJIL = str15;
        this.LJJIJIL = z2;
        this.LJJIJL = z3;
        this.LJJIJLIJ = str16;
        this.LJJIL = str17;
        this.LJJIZ = showType;
        this.LJJJ = "{}";
        this.LJJJI = "";
        this.LJJJIL = "";
        this.LJJJJ = "";
        this.LJJJJI = "click_label";
        this.LJJJJIZL = "video_anchor";
        this.LJJJJJ = "";
        this.LJJJJJL = "";
        this.LJJJJL = "";
        this.LJJJJLI = "";
        this.LJJJJLL = "";
        this.LJJJJZ = "";
        this.LJJJJZI = "";
        this.LJJJLIIL = "";
        this.LJJJLL = "";
        this.LJJJLZIJ = "";
        this.LJJJZ = "";
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJJLIIIJJIZ = "0";
        this.LJJLIIIJL = "0";
        this.LJJLIIIJLJLI = "0";
        this.LJJLIIIJLLLLLLLZ = "0";
        this.LJJLIL = "";
        this.LJJLL = "";
        if (str6.length() > 0) {
            try {
                JsonElement jsonElement = C19776212Iz.LIZLLL.parse(str6);
                if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (true ^ asJsonObject.isJsonNull())) {
                    for (String str18 : asJsonObject.keySet()) {
                        JsonElement jsonElement2 = asJsonObject.get(str18);
                        if (jsonElement2 != null) {
                            if (jsonElement2.isJsonPrimitive()) {
                                Intrinsics.checkNotNull(str18);
                                String asString = jsonElement2.getAsString();
                                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                                LJ(str18, asString);
                            } else {
                                Intrinsics.checkNotNull(str18);
                                String string = jsonElement2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                LJ(str18, string);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.blo.gam167", "gexp", "java/lang/Throwable", ProfileManager.VERSION);
                C1EWE.LIZLLL("Error parsing json", null, th);
            }
        }
    }
}
