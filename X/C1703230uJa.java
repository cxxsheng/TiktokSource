package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0uJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703230uJa {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("sample_interval")
    public Long LIZIZ = 0L;

    @SerializedName("warn_interval")
    public Long LIZJ = 0L;

    @SerializedName("show_toast_threshold")
    public Integer LIZLLL = 0;

    @SerializedName("show_dialog_threshold")
    public Integer LJ = 0;

    @SerializedName("crash_threshold")
    public Integer LJFF = 0;

    public final void LJFF() {
        this.LIZ = true;
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Integer num = this.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        Integer num2 = this.LJ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 5;
        }
        int iMin = Math.min(iIntValue, iIntValue2);
        Integer num3 = this.LJFF;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 7;
        }
        return Math.min(iMin, iIntValue3);
    }

    public final void LJ(Integer num) {
        this.LJFF = num;
    }

    public final void LJI(Long l) {
        this.LIZIZ = l;
    }

    public final void LJII(Integer num) {
        this.LJ = num;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIIZ(Long l) {
        this.LIZJ = l;
    }
}
