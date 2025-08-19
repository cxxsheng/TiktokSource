package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1Co9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245621Co9 {
    public boolean LIZ;

    @SerializedName("call_voice_icon_style")
    public Integer LIZIZ = 0;

    @SerializedName("enable_psort_recommend")
    public Integer LIZJ = 0;

    @SerializedName("click_frequency_control")
    public Double LIZLLL;

    @SerializedName("unclick_frequency_control")
    public Double LJ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Double LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Double LIZLLL() {
        return this.LJ;
    }

    static {
        new C2245621Co9();
        Integer.valueOf(1);
        Double.valueOf(1.0d);
        Double.valueOf(2.0d);
    }

    public C2245621Co9() {
        Double dValueOf = Double.valueOf(0.0d);
        this.LIZLLL = dValueOf;
        this.LJ = dValueOf;
    }

    public final void LJ(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJFF(Integer num) {
        this.LIZJ = num;
    }
}
