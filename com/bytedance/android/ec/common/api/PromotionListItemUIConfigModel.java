package com.bytedance.android.ec.common.api;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionListItemUIConfigModel {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final List<Integer> LIZJ;
    public final List<Integer> LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final List<Integer> LJII;
    public final Integer LJIIIIZZ;
    public final float LJIIIZ;

    public PromotionListItemUIConfigModel() {
        this(null, null, null, null, null, null, null, null, null, 0.0f, 1023, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionListItemUIConfigModel)) {
            return false;
        }
        PromotionListItemUIConfigModel promotionListItemUIConfigModel = (PromotionListItemUIConfigModel) obj;
        return Intrinsics.areEqual(this.LIZ, promotionListItemUIConfigModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, promotionListItemUIConfigModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, promotionListItemUIConfigModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, promotionListItemUIConfigModel.LIZLLL) && Intrinsics.areEqual(this.LJ, promotionListItemUIConfigModel.LJ) && Intrinsics.areEqual(this.LJFF, promotionListItemUIConfigModel.LJFF) && Intrinsics.areEqual(this.LJI, promotionListItemUIConfigModel.LJI) && Intrinsics.areEqual(this.LJII, promotionListItemUIConfigModel.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, promotionListItemUIConfigModel.LJIIIIZZ) && Float.compare(this.LJIIIZ, promotionListItemUIConfigModel.LJIIIZ) == 0;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJI;
        int iHashCode5 = (((iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        Integer num6 = this.LJIIIIZZ;
        return ((iHashCode5 + (num6 != null ? num6.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJIIIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionListItemUIConfigModel(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", padding=");
        sb.append(this.LIZJ);
        sb.append(", margin=");
        sb.append(this.LIZLLL);
        sb.append(", indexWidth=");
        sb.append(this.LJ);
        sb.append(", indexHeight=");
        sb.append(this.LJFF);
        sb.append(", indexMinWidth=");
        sb.append(this.LJI);
        sb.append(", indexPadding=");
        sb.append(this.LJII);
        sb.append(", explainBackground=");
        sb.append(this.LJIIIIZZ);
        sb.append(", radii=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getExplainBackground() {
        return this.LJIIIIZZ;
    }

    public final Integer getHeight() {
        return this.LIZIZ;
    }

    public final Integer getIndexHeight() {
        return this.LJFF;
    }

    public final Integer getIndexMinWidth() {
        return this.LJI;
    }

    public final List<Integer> getIndexPadding() {
        return this.LJII;
    }

    public final Integer getIndexWidth() {
        return this.LJ;
    }

    public final List<Integer> getMargin() {
        return this.LIZLLL;
    }

    public final List<Integer> getPadding() {
        return this.LIZJ;
    }

    public final float getRadii() {
        return this.LJIIIZ;
    }

    public final Integer getWidth() {
        return this.LIZ;
    }

    public PromotionListItemUIConfigModel(Integer num, Integer num2, List padding, List margin, Integer num3, Integer num4, Integer num5, List indexPadding, Integer num6, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        num = (i & 1) != 0 ? null : num;
        num2 = (i & 2) != 0 ? null : num2;
        padding = (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : padding;
        margin = (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : margin;
        num3 = (i & 16) != 0 ? null : num3;
        num4 = (i & 32) != 0 ? null : num4;
        num5 = (i & 64) != 0 ? null : num5;
        indexPadding = (i & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : indexPadding;
        num6 = (i & 256) != 0 ? null : num6;
        f = (i & 512) != 0 ? 0.0f : f;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(margin, "margin");
        Intrinsics.checkNotNullParameter(indexPadding, "indexPadding");
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = padding;
        this.LIZLLL = margin;
        this.LJ = num3;
        this.LJFF = num4;
        this.LJI = num5;
        this.LJII = indexPadding;
        this.LJIIIIZZ = num6;
        this.LJIIIZ = f;
    }
}
