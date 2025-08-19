package X;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.15YZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YZ extends ECApiData {

    @SerializedName("item_list")
    public List<C15YX> a;

    @SerializedName("nick_name")
    public String b;

    @SerializedName("max_num")
    public int c = 1000000;

    @SerializedName("stock_reduction")
    public int d;

    @SerializedName("deposit_find_goods_rule")
    public C14PA e;

    @SerializedName("privileges")
    public List<C20580015Yd> f;

    @SerializedName("after_sale_service")
    public C20580715Yk g;

    @SerializedName("delivery_delay_time_rule")
    public C14P9 h;

    public final C20580715Yk LIZ() {
        return this.g;
    }

    public final C14P9 LIZIZ() {
        return this.h;
    }

    public final C14PA LIZJ() {
        return this.e;
    }

    public final List<C15YX> LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.b;
    }

    public final List<C20580015Yd> LJFF() {
        return this.f;
    }

    public final int LJI() {
        return this.c;
    }

    public final int LJII() {
        return this.d;
    }
}
