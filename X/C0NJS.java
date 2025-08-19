package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NJS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJS {

    @SerializedName("lynx_schema")
    public String LIZ;

    @SerializedName("predict_height")
    public int LIZIZ;

    @SerializedName("fixed_height")
    public int LIZJ;

    @SerializedName("span_ratio")
    public float LIZLLL;

    @SerializedName("form_modifiable")
    public Boolean LJ;

    @SerializedName("edge")
    public C0NJT LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NJS)) {
            return false;
        }
        C0NJS c0njs = (C0NJS) obj;
        return Intrinsics.areEqual(this.LIZ, c0njs.LIZ) && this.LIZIZ == c0njs.LIZIZ && this.LIZJ == c0njs.LIZJ && Float.compare(this.LIZLLL, c0njs.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c0njs.LJ) && Intrinsics.areEqual(this.LJFF, c0njs.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        Boolean bool = this.LJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C0NJT c0njt = this.LJFF;
        return iHashCode2 + (c0njt != null ? c0njt.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopLynxItemConfigVO(lynxSchema=");
        sb.append(this.LIZ);
        sb.append(", predictHeight=");
        sb.append(this.LIZIZ);
        sb.append(", fixedHeight=");
        sb.append(this.LIZJ);
        sb.append(", spanRatio=");
        sb.append(this.LIZLLL);
        sb.append(", formModifiable=");
        sb.append(this.LJ);
        sb.append(", edge=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0NJT LIZ() {
        return this.LJFF;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public C0NJS() {
        this(null, 0, 0, 1.0f, Boolean.FALSE, null);
    }

    public C0NJS(String str, int i, int i2, float f, Boolean bool, C0NJT c0njt) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = bool;
        this.LJFF = c0njt;
    }
}
