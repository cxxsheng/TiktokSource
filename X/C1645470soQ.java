package X;

import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0soQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645470soQ {

    @SerializedName("request_page")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZIZ;

    @SerializedName("total_price")
    public int LIZJ;

    @SerializedName("plugin_info")
    public ArrayList<PluginInfo> LIZLLL = new ArrayList<>();

    @SerializedName("config_id")
    public long LJ;

    @SerializedName("series_gift_list")
    public ArrayList<SeriesGift> LJFF;

    @SerializedName("series_name")
    public String LJI;

    @SerializedName("after_send_schema")
    public String LJII;

    @SerializedName("to_recharge_params")
    public Map<String, String> LJIIIIZZ;

    @SerializedName("toolbar_card_name")
    public String LJIIIZ;

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final ArrayList<PluginInfo> LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final ArrayList<SeriesGift> LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final Map<String, String> LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }
}
