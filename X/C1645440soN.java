package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0soN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645440soN {

    @SerializedName("gift_id")
    public long LIZ;

    @SerializedName("gift_count")
    public int LIZIZ;

    @SerializedName("gift_type")
    public String LIZJ;

    @SerializedName("allow_charge")
    public int LIZLLL;

    @SerializedName("args")
    public C1645470soQ LJ;

    @SerializedName("gift_buff_level")
    public int LJFF;

    @SerializedName("group_id")
    public String LJI;

    @SerializedName("end_combo")
    public boolean LJII;

    @SerializedName("send_type")
    public int LJIIIIZZ;

    @SerializedName("gift_source")
    public String LJIIIZ;

    @SerializedName("source")
    public String LJIIJ;

    @SerializedName("to_user_info")
    public IBaseUser LJIIL;

    @SerializedName("send_scene")
    public int LJIILIIL;

    @SerializedName("receiver_type")
    public Integer LJIILJJIL;

    @SerializedName("to_user_ids")
    public List<String> LJIILL;

    @SerializedName("panel_locate_remember")
    public boolean LJIILLIIL;

    @SerializedName("to_user_id")
    public String LJIIJJI = "";

    @SerializedName("disable_big_gift_combo")
    public Object LJIIZILJ = Boolean.FALSE;

    @SerializedName("get_result_when_gift_transaction_finish")
    public boolean LJIJ = true;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final C1645470soQ LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final Object LIZLLL() {
        return this.LJIIZILJ;
    }

    public final boolean LJ() {
        return this.LJIJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final long LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public final boolean LJIIJ() {
        return this.LJIILLIIL;
    }

    public final Integer LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final int LJIIL() {
        return this.LJIILIIL;
    }

    public final int LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILJJIL() {
        return this.LJIIJ;
    }

    public final String LJIILL() {
        return this.LJIIJJI;
    }

    public final List<String> LJIILLIIL() {
        return this.LJIILL;
    }

    public final IBaseUser LJIIZILJ() {
        return this.LJIIL;
    }

    public final boolean LJIJ() {
        return this.LJII;
    }

    public final void LJIJI(String str) {
        this.LIZJ = str;
    }
}
