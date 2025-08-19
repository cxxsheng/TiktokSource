package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Ajk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275210Ajk {

    @SerializedName("load_more_mode")
    public final int LIZ;

    @SerializedName("reverse_size_on_net_quality")
    public boolean LIZJ;

    @SerializedName("reverse_size_on_loss")
    public boolean LIZLLL;

    @SerializedName("room_check_on_loss_enable")
    public boolean LJI;

    @SerializedName("smart_prefetch_size")
    public int LIZIZ = 2;

    @SerializedName("net_quality_weight")
    public float LJ = 0.6f;

    @SerializedName("loss_weight")
    public float LJFF = 0.4f;

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final float LJFF() {
        return this.LJFF;
    }

    public final float LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        if (this.LIZ != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZ == 3) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }
}
