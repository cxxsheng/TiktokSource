package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1B49, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B49 {

    @SerializedName("show_cnt")
    public Integer LIZ;

    @SerializedName("closed")
    public Integer LIZIZ;

    @SerializedName("strategy")
    public Integer LIZJ;

    @SerializedName("last_show_time")
    public Long LIZLLL;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C1B49() {
        this(0, 0, -1, -1L);
    }

    public final void LJ(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJFF(Long l) {
        this.LIZLLL = l;
    }

    public final void LJI(Integer num) {
        this.LIZ = num;
    }

    public final void LJII(Integer num) {
        this.LIZJ = num;
    }

    public C1B49(Integer num, Integer num2, Integer num3, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = l;
    }
}
