package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335160kjv {

    @SerializedName("show_title_always_on_navibar")
    public final boolean LIZ;

    @SerializedName("show_title_under_navibar")
    public final boolean LIZIZ;

    @SerializedName("show_big_materials")
    public final boolean LIZJ;

    @SerializedName("sub_detail_follow_previous_model_info")
    public final boolean LIZLLL;

    @SerializedName("music_collect_show_toast")
    public final boolean LJ;

    @SerializedName("trend_collect_show_toast")
    public final boolean LJFF;

    @SerializedName("trend_collect_show_popbar_title")
    public final String LJI;

    @SerializedName("trend_collect_show_popbar_subtitle")
    public final String LJII;

    @SerializedName("music_collect_show_popbar_title")
    public final String LJIIIIZZ;

    @SerializedName("music_collect_show_popbar_subtitle")
    public final String LJIIIZ;

    @SerializedName("trend_inflow_collect_show_toast")
    public final boolean LJIIJ;

    @SerializedName("trend_inflow_collect_show_popbar")
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335160kjv)) {
            return false;
        }
        C1335160kjv c1335160kjv = (C1335160kjv) obj;
        return this.LIZ == c1335160kjv.LIZ && this.LIZIZ == c1335160kjv.LIZIZ && this.LIZJ == c1335160kjv.LIZJ && this.LIZLLL == c1335160kjv.LIZLLL && this.LJ == c1335160kjv.LJ && this.LJFF == c1335160kjv.LJFF && Intrinsics.areEqual(this.LJI, c1335160kjv.LJI) && Intrinsics.areEqual(this.LJII, c1335160kjv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1335160kjv.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1335160kjv.LJIIIZ) && this.LJIIJ == c1335160kjv.LJIIJ && this.LJIIJJI == c1335160kjv.LJIIJJI;
    }

    public final int hashCode() {
        int i = (((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "TrendsDetailUI(showTitleAlwaysOnNavibar=" + this.LIZ + ", showTitleUnderNavibar=" + this.LIZIZ + ", showBigMaterials=" + this.LIZJ + ", subDetailFollowPreviousModelInfo=" + this.LIZLLL + ", musicCollectShowToast=" + this.LJ + ", trendsCollectShowToast=" + this.LJFF + ", trendCollectShowPopbarTitle=" + this.LJI + ", trendCollectShowPopbarSubtitle=" + this.LJII + ", musicCollectShowPopbarTitle=" + this.LJIIIIZZ + ", musicCollectShowPopbarSubtitle=" + this.LJIIIZ + ", trendInflowCollectShowToast=" + this.LJIIJ + ", trendInflowCollectShowPopbar=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJJI;
    }

    public final boolean LJIIJ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJJI() {
        return this.LJFF;
    }

    public C1335160kjv() {
        this(false, true, true, true, true, true, null, null, null, null, false, false);
    }

    public C1335160kjv(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, String str2, String str3, String str4, boolean z7, boolean z8) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = z7;
        this.LJIIJJI = z8;
    }
}
