package com.bytedance.android.ec.model.response;

import android.graphics.Rect;
import android.view.View;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECProductBottomStruct {

    @SerializedName("items")
    public final List<ECProductBottomItem> LIZ;

    @SerializedName("jump_url")
    public final String LIZIZ;

    @SerializedName("poi")
    public final List<ECSpannableText> LIZJ;

    @SerializedName("background")
    public final String LIZLLL;

    @SerializedName("left_icon")
    public final String LJ;

    @SerializedName("right_icon")
    public final String LJFF;

    @SerializedName("origin_min_price")
    public final long LJI;

    @SerializedName("min_price")
    public final long LJII;

    @SerializedName("event_params")
    public final Map<String, String> LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final Rect LJIILIIL;
    public final Rect LJIILJJIL;
    public Function2<? super View, ? super Integer, Unit> LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECProductBottomStruct)) {
            return false;
        }
        ECProductBottomStruct eCProductBottomStruct = (ECProductBottomStruct) obj;
        return Intrinsics.areEqual(this.LIZ, eCProductBottomStruct.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCProductBottomStruct.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCProductBottomStruct.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCProductBottomStruct.LIZLLL) && Intrinsics.areEqual(this.LJ, eCProductBottomStruct.LJ) && Intrinsics.areEqual(this.LJFF, eCProductBottomStruct.LJFF) && this.LJI == eCProductBottomStruct.LJI && this.LJII == eCProductBottomStruct.LJII && Intrinsics.areEqual(this.LJIIIIZZ, eCProductBottomStruct.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, eCProductBottomStruct.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, eCProductBottomStruct.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, eCProductBottomStruct.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, eCProductBottomStruct.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, eCProductBottomStruct.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, eCProductBottomStruct.LJIILJJIL);
    }

    public final int hashCode() {
        List<ECProductBottomItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<ECSpannableText> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = str4 == null ? 0 : str4.hashCode();
        long j = this.LJI;
        int i = (((iHashCode5 + iHashCode6) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        int iHashCode7 = (i2 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Rect rect = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (rect == null ? 0 : rect.hashCode())) * 31;
        Rect rect2 = this.LJIILJJIL;
        return iHashCode12 + (rect2 != null ? rect2.hashCode() : 0);
    }

    public final String toString() {
        return "ECProductBottomStruct(items=" + this.LIZ + ", jumpUrl=" + this.LIZIZ + ", poi=" + this.LIZJ + ", background=" + this.LIZLLL + ", leftIcon=" + this.LJ + ", rightIcon=" + this.LJFF + ", originMinPrice=" + this.LJI + ", combinationMinPrice=" + this.LJII + ", eventParams=" + this.LJIIIIZZ + ", backgroundRes=" + this.LJIIIZ + ", leftRes=" + this.LJIIJ + ", rightRes=" + this.LJIIJJI + ", arrowRes=" + this.LJIIL + ", backgroundMargin=" + this.LJIILIIL + ", arrowMargin=" + this.LJIILJJIL + ')';
    }

    public final Rect getArrowMargin() {
        return this.LJIILJJIL;
    }

    public final Integer getArrowRes() {
        return this.LJIIL;
    }

    public final String getBackground() {
        return this.LIZLLL;
    }

    public final Rect getBackgroundMargin() {
        return this.LJIILIIL;
    }

    public final Integer getBackgroundRes() {
        return this.LJIIIZ;
    }

    public final Function2<View, Integer, Unit> getClickListener() {
        return this.LJIILL;
    }

    public final long getCombinationMinPrice() {
        return this.LJII;
    }

    public final List<ECProductBottomItem> getItems() {
        return this.LIZ;
    }

    public final String getLeftIcon() {
        return this.LJ;
    }

    public final Integer getLeftRes() {
        return this.LJIIJ;
    }

    public final long getOriginMinPrice() {
        return this.LJI;
    }

    public final List<ECSpannableText> getPoi() {
        return this.LIZJ;
    }

    public final String getRightIcon() {
        return this.LJFF;
    }

    public final Integer getRightRes() {
        return this.LJIIJJI;
    }

    public ECProductBottomStruct() {
        this(null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, null, null);
    }

    public final void setClickListener(Function2<? super View, ? super Integer, Unit> function2) {
        this.LJIILL = function2;
    }

    public ECProductBottomStruct(List<ECProductBottomItem> list, String str, List<ECSpannableText> list2, String str2, String str3, String str4, long j, long j2, Map<String, String> map, Integer num, Integer num2, Integer num3, Integer num4, Rect rect, Rect rect2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = list2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = map;
        this.LJIIIZ = num;
        this.LJIIJ = num2;
        this.LJIIJJI = num3;
        this.LJIIL = num4;
        this.LJIILIIL = rect;
        this.LJIILJJIL = rect2;
    }
}
