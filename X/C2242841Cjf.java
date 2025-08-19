package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1Cjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242841Cjf {

    @SerializedName("send_order_id")
    public String LIZ;

    @SerializedName("send_flame_amount")
    public String LIZIZ;

    @SerializedName("has_reply")
    public boolean LIZJ;

    @SerializedName("send_text")
    public String LIZLLL;

    @SerializedName("reply_text")
    public String LJ;

    @SerializedName("order_status")
    public Integer LJFF;

    @SerializedName("order_status_text")
    public String LJI;

    @SerializedName("order_type")
    public final Integer LJII;

    @SerializedName("order_status_schema")
    public final String LJIIIIZZ;

    public final void LJIIJ() {
        this.LIZJ = true;
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIIZ() {
        Integer num = this.LJII;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }
}
