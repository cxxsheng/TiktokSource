package com.bytedance.android.ec.model.live;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECElementText {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("size")
    public final Integer LIZJ;

    @SerializedName("bold")
    public final boolean LIZLLL;

    @SerializedName("background")
    public final ECUrlModel LJ;

    @SerializedName("max_width")
    public final long LJFF;

    @SerializedName("ellipsis")
    public final boolean LJI;

    @SerializedName("font_type")
    public final Integer LJII;

    @SerializedName("weight")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementText)) {
            return false;
        }
        ECElementText eCElementText = (ECElementText) obj;
        return Intrinsics.areEqual(this.LIZ, eCElementText.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCElementText.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCElementText.LIZJ) && this.LIZLLL == eCElementText.LIZLLL && Intrinsics.areEqual(this.LJ, eCElementText.LJ) && this.LJFF == eCElementText.LJFF && this.LJI == eCElementText.LJI && Intrinsics.areEqual(this.LJII, eCElementText.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, eCElementText.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        ECUrlModel eCUrlModel = this.LJ;
        int iHashCode4 = eCUrlModel == null ? 0 : eCUrlModel.hashCode();
        long j = this.LJFF;
        int i = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Integer num2 = this.LJII;
        int iHashCode5 = (i + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIIIIZZ;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementText(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(", bold=");
        sb.append(this.LIZLLL);
        sb.append(", image=");
        sb.append(this.LJ);
        sb.append(", maxWidth=");
        sb.append(this.LJFF);
        sb.append(", ellipsis=");
        sb.append(this.LJI);
        sb.append(", fontFamilyType=");
        sb.append(this.LJII);
        sb.append(", fontWeight=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJII;
    }

    public final Integer LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean getBold() {
        return this.LIZLLL;
    }

    public final String getColor() {
        return this.LIZIZ;
    }

    public final boolean getEllipsis() {
        return this.LJI;
    }

    public final ECUrlModel getImage() {
        return this.LJ;
    }

    public final long getMaxWidth() {
        return this.LJFF;
    }

    public final Integer getSize() {
        return this.LIZJ;
    }

    public final String getText() {
        return this.LIZ;
    }

    public ECElementText() {
        this(null, null, null, false, null, 0L, false, null, null);
    }

    public final void setText(String str) {
        this.LIZ = str;
    }

    public ECElementText(String str, String str2, Integer num, boolean z, ECUrlModel eCUrlModel, long j, boolean z2, Integer num2, Integer num3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = z;
        this.LJ = eCUrlModel;
        this.LJFF = j;
        this.LJI = z2;
        this.LJII = num2;
        this.LJIIIIZZ = num3;
    }
}
