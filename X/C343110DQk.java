package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0DQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343110DQk {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("amount")
    public final Integer LIZLLL;

    @SerializedName("threshold")
    public final Integer LJ;

    @SerializedName("left_seconds")
    public final Integer LJFF;

    @SerializedName("discount")
    public final Double LJI;

    @SerializedName("type")
    public final Integer LJII;

    @SerializedName("type_str")
    public final String LJIIIIZZ;

    @SerializedName("expire_time")
    public final String LJIIIZ;

    @SerializedName("apply_status")
    public Integer LJIIJ;

    @SerializedName("app_link")
    public final String LJIIJJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C342040DMh LJIIL;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final Integer LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final C342040DMh LJFF() {
        return this.LJIIL;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final Integer LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIIZ() {
        Integer num = this.LJIIJ;
        if (num == null || num.intValue() != 0) {
            Integer num2 = this.LJIIJ;
            if (num2 != null && num2.intValue() == 3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean LJIIJ() {
        Integer num;
        Integer num2 = this.LJIIJ;
        if ((num2 != null && num2.intValue() == 1) || ((num = this.LJIIJ) != null && num.intValue() == 2)) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI(Integer num) {
        this.LJIIJ = num;
    }
}
