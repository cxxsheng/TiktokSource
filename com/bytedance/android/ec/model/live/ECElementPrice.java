package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECElementPrice {

    @SerializedName("price")
    public final long LIZ;

    @SerializedName("font_size")
    public final long LIZIZ;

    @SerializedName("color")
    public final String LIZJ;

    @SerializedName("bold")
    public final boolean LIZLLL;

    @SerializedName("max_width")
    public final long LJ;

    @SerializedName("decimal_font_size")
    public final long LJFF;

    @SerializedName("symbol_font_size")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementPrice)) {
            return false;
        }
        ECElementPrice eCElementPrice = (ECElementPrice) obj;
        return this.LIZ == eCElementPrice.LIZ && this.LIZIZ == eCElementPrice.LIZIZ && Intrinsics.areEqual(this.LIZJ, eCElementPrice.LIZJ) && this.LIZLLL == eCElementPrice.LIZLLL && this.LJ == eCElementPrice.LJ && this.LJFF == eCElementPrice.LJFF && this.LJI == eCElementPrice.LJI;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        int i3 = this.LIZLLL ? 1231 : 1237;
        long j3 = this.LJ;
        int i4 = (((iHashCode + i3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJFF;
        long j5 = this.LJI;
        return ((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) ((j5 >>> 32) ^ j5));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementPrice(price=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(", color=");
        sb.append(this.LIZJ);
        sb.append(", bold=");
        sb.append(this.LIZLLL);
        sb.append(", maxWidth=");
        sb.append(this.LJ);
        sb.append(", decimalFontSize=");
        sb.append(this.LJFF);
        sb.append(", symbolFontSize=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getBold() {
        return this.LIZLLL;
    }

    public final String getColor() {
        return this.LIZJ;
    }

    public final long getDecimalFontSize() {
        return this.LJFF;
    }

    public final long getFontSize() {
        return this.LIZIZ;
    }

    public final long getMaxWidth() {
        return this.LJ;
    }

    public final long getPrice() {
        return this.LIZ;
    }

    public final long getSymbolFontSize() {
        return this.LJI;
    }

    public ECElementPrice() {
        this(0L, 0L, null, false, 0L, 0L, 0L);
    }

    public ECElementPrice(long j, long j2, String str, boolean z, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = j5;
    }
}
