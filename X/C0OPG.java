package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.response.BizExtendParam;
import com.bytedance.android.ec.model.response.Product;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0OPG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPG extends ECApiData {

    @SerializedName("image")
    public C0ONV a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C622930OOq b;

    @SerializedName("benefits")
    public C0OQ5 c;

    @SerializedName("price")
    public C623060OPd d;

    @SerializedName("purchase")
    public C0OOL e;

    @SerializedName("blank")
    public C0OOQ f;

    @SerializedName("extend")
    public C622630ONm g;

    @SerializedName("product")
    public Product h;

    @SerializedName("promotion_id")
    public String i;

    @SerializedName("status")
    public int j;

    @SerializedName("index")
    public Integer k;

    @SerializedName("real_index")
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("biz_extend_param")
    public BizExtendParam f1916m;

    @SerializedName("event_param")
    public Map<String, String> n;

    @SerializedName("standard_event_track")
    public StandardEventTrack o;

    @SerializedName("track")
    public C0ON6 p;

    public final C0OQ5 LIZ() {
        return this.c;
    }

    public final BizExtendParam LIZIZ() {
        return this.f1916m;
    }

    public final C0OOQ LIZJ() {
        return this.f;
    }

    public final Map<String, String> LIZLLL() {
        return this.n;
    }

    public final C622630ONm LJ() {
        return this.g;
    }

    public final C0ONV LJFF() {
        return this.a;
    }

    public final Integer LJI() {
        return this.k;
    }

    public final C623060OPd LJII() {
        return this.d;
    }

    public final Product LJIIIIZZ() {
        return this.h;
    }

    public final C0OOL LJIIIZ() {
        return this.e;
    }

    public final Integer LJIIJ() {
        return this.l;
    }

    public final StandardEventTrack LJIIJJI() {
        return this.o;
    }

    public final C622930OOq LJIIL() {
        return this.b;
    }

    public final C0ON6 LJIILIIL() {
        return this.p;
    }

    public final String getPromotionId() {
        return this.i;
    }

    public final int getStatus() {
        return this.j;
    }
}
