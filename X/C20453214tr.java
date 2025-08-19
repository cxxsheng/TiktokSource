package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.14tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20453214tr {

    @SerializedName("msg_type")
    public Integer LIZ = 0;

    @SerializedName("only_collect_msg")
    public Integer LIZIZ = 0;

    @SerializedName("refresh_when_enter_chat")
    public Integer LIZJ = 0;

    @SerializedName("is_open")
    public Integer LIZLLL = 0;

    @SerializedName("refresh_cache_time")
    public Integer LJ = 0;

    @SerializedName("is_support_schedule_refresh")
    public Integer LJFF = 0;
    public int LJI = 50;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        int iIntValue;
        Integer num = this.LJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iIntValue * 1000;
    }

    public final boolean LIZJ() {
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        Integer num = this.LIZLLL;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        Integer num = this.LIZJ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        Integer num = this.LJFF;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void LJI(Integer num) {
        this.LIZ = num;
    }

    public final void LJII(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LJ = num;
    }

    public final void LJIIIZ(Integer num) {
        this.LIZJ = num;
    }

    public final void LJIIJ(Integer num) {
        this.LJFF = num;
    }
}
