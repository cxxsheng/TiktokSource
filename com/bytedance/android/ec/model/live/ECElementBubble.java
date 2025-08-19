package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECElementBubble {

    @SerializedName("height")
    public final long LIZ;

    @SerializedName("border_radius")
    public final long LIZIZ;

    @SerializedName("background_color")
    public final String LIZJ;

    @SerializedName("border_color")
    public final String LIZLLL;

    @SerializedName("text")
    public final String LJ;

    @SerializedName("font_size")
    public final long LJFF;

    @SerializedName("color")
    public final String LJI;

    @SerializedName("horizontal_padding")
    public final long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementBubble)) {
            return false;
        }
        ECElementBubble eCElementBubble = (ECElementBubble) obj;
        return this.LIZ == eCElementBubble.LIZ && this.LIZIZ == eCElementBubble.LIZIZ && Intrinsics.areEqual(this.LIZJ, eCElementBubble.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCElementBubble.LIZLLL) && Intrinsics.areEqual(this.LJ, eCElementBubble.LJ) && this.LJFF == eCElementBubble.LJFF && Intrinsics.areEqual(this.LJI, eCElementBubble.LJI) && this.LJII == eCElementBubble.LJII;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j3 = this.LJFF;
        int i3 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str4 = this.LJI;
        int iHashCode4 = str4 != null ? str4.hashCode() : 0;
        long j4 = this.LJII;
        return ((i3 + iHashCode4) * 31) + ((int) ((j4 >>> 32) ^ j4));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementBubble(height=");
        sb.append(this.LIZ);
        sb.append(", borderRadius=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZJ);
        sb.append(", borderColor=");
        sb.append(this.LIZLLL);
        sb.append(", text=");
        sb.append(this.LJ);
        sb.append(", fontSize=");
        sb.append(this.LJFF);
        sb.append(", color=");
        sb.append(this.LJI);
        sb.append(", horizontalPadding=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.LIZJ;
    }

    public final String getBorderColor() {
        return this.LIZLLL;
    }

    public final long getBorderRadius() {
        return this.LIZIZ;
    }

    public final String getColor() {
        return this.LJI;
    }

    public final long getFontSize() {
        return this.LJFF;
    }

    public final long getHeight() {
        return this.LIZ;
    }

    public final long getHorizontalPadding() {
        return this.LJII;
    }

    public final String getText() {
        return this.LJ;
    }

    public ECElementBubble() {
        this(0L, 0L, null, null, null, 0L, null, 0L);
    }

    public ECElementBubble(long j, long j2, String str, String str2, String str3, long j3, String str4, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = j3;
        this.LJI = str4;
        this.LJII = j4;
    }
}
