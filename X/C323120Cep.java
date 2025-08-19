package X;

import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323120Cep {

    @SerializedName("integer_font")
    public final FontStyle LIZ;

    @SerializedName("decimal_font")
    public final FontStyle LIZIZ;

    @SerializedName("tag_font")
    public final FontStyle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C323120Cep)) {
            return false;
        }
        C323120Cep c323120Cep = (C323120Cep) obj;
        return Intrinsics.areEqual(this.LIZ, c323120Cep.LIZ) && Intrinsics.areEqual(this.LIZIZ, c323120Cep.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c323120Cep.LIZJ);
    }

    public final int hashCode() {
        FontStyle fontStyle = this.LIZ;
        int iHashCode = (fontStyle == null ? 0 : fontStyle.hashCode()) * 31;
        FontStyle fontStyle2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fontStyle2 == null ? 0 : fontStyle2.hashCode())) * 31;
        FontStyle fontStyle3 = this.LIZJ;
        return iHashCode2 + (fontStyle3 != null ? fontStyle3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceFont(integerFont=");
        sb.append(this.LIZ);
        sb.append(", decimalFont=");
        sb.append(this.LIZIZ);
        sb.append(", yuanFont=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FontStyle LIZ() {
        return this.LIZIZ;
    }

    public final FontStyle LIZIZ() {
        return this.LIZ;
    }

    public final FontStyle LIZJ() {
        return this.LIZJ;
    }

    public C323120Cep() {
        this(null, null, null);
    }

    public C323120Cep(FontStyle fontStyle, FontStyle fontStyle2, FontStyle fontStyle3) {
        this.LIZ = fontStyle;
        this.LIZIZ = fontStyle2;
        this.LIZJ = fontStyle3;
    }
}
