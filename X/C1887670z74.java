package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887670z74 {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("algorithm")
    public Integer LIZIZ;

    @SerializedName("sharp_template")
    public Integer LIZJ;

    @SerializedName("wt")
    public Float LIZLLL;

    @SerializedName("thr")
    public Float LJ;

    @SerializedName("ovrt")
    public Float LJFF;

    @SerializedName("adaptive")
    public Boolean LJI;

    @SerializedName("g0")
    public Float LJII;

    @SerializedName("lc_wt_thr")
    public Float LJIIIIZZ;

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C1887670z74() {
        Boolean bool = Boolean.FALSE;
        this.LIZ = bool;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        Float fValueOf = Float.valueOf(0.0f);
        this.LIZLLL = fValueOf;
        this.LJ = fValueOf;
        this.LJFF = fValueOf;
        this.LJI = bool;
        this.LJII = fValueOf;
        this.LJIIIIZZ = fValueOf;
    }

    public final C1887070z66 LIZ() {
        if (!Intrinsics.areEqual(this.LIZ, Boolean.TRUE)) {
            return null;
        }
        Integer num = this.LIZIZ;
        Integer num2 = this.LIZJ;
        Float f = this.LIZLLL;
        Float f2 = this.LJ;
        Float f3 = this.LJFF;
        Boolean bool = this.LJI;
        Float f4 = this.LJII;
        Float f5 = this.LJIIIIZZ;
        if (num == null || num2 == null || f == null || f2 == null || f3 == null || bool == null || f4 == null || f5 == null) {
            return null;
        }
        int iIntValue = num.intValue();
        num2.intValue();
        return new C1887070z66(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue(), f5.floatValue(), iIntValue, bool.booleanValue());
    }
}
