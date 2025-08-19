package X;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.LimitInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupBodyExtraInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupBodyInfo;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ToastInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143210fkK {

    @SerializedName("popup_key")
    public final String LIZ;

    @SerializedName("style")
    public final int LIZIZ;

    @SerializedName("button")
    public final ButtonInfo LIZJ;

    @SerializedName("toast")
    public final ToastInfo LIZLLL;

    @SerializedName("head_text")
    public final String LJ;

    @SerializedName("foot_text")
    public final String LJFF;

    @SerializedName("body")
    public final PopupBodyInfo LJI;

    @SerializedName("body_extra")
    public final PopupBodyExtraInfo LJII;

    @SerializedName("log_extra")
    public final JsonElement LJIIIIZZ;

    @SerializedName("log_event_info")
    public final C1143180fkH LJIIIZ;

    @SerializedName("limit_info")
    public final LimitInfo LJIIJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C1143260fkP LJIIJJI;

    @SerializedName("align_context")
    public final boolean LJIIL;

    @SerializedName("is_out_side_cancel")
    public final boolean LJIILIIL;

    @SerializedName("image_url")
    public final String LJIILJJIL;

    @SerializedName("use_lynx")
    public final boolean LJIILL;

    @SerializedName("use_polaris")
    public final boolean LJIILLIIL;

    @SerializedName("lynx_schema")
    public final String LJIIZILJ;

    @SerializedName("current_time")
    public final long LJIJ;

    @SerializedName("countdown_end_time")
    public final long LJIJI;

    @SerializedName("popup_v2")
    public final PopupStruct LJIJJ;

    @SerializedName("pop_scenes")
    public final List<String> LJIJJLI;

    @SerializedName("pop_delay")
    public final double LJIL;
    public boolean LJJ;
    public String LJJI;
    public JSONObject LJJIFFI;
    public boolean LJJII;

    public final boolean LIZ() {
        return this.LJIIL;
    }

    public final ButtonInfo LIZIZ() {
        return this.LIZJ;
    }

    public final C1143260fkP LIZJ() {
        return this.LJIIJJI;
    }

    public final LimitInfo LIZLLL() {
        return this.LJIIJ;
    }

    public final C1143180fkH LJ() {
        return this.LJIIIZ;
    }

    public final JsonElement LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJIIZILJ;
    }

    public final double LJII() {
        return this.LJIL;
    }

    public final String LJIIIIZZ() {
        return this.LIZ;
    }

    public final PopupStruct LJIIIZ() {
        return this.LJIJJ;
    }

    public final ToastInfo LJIIJ() {
        return this.LIZLLL;
    }

    public final boolean LJIIJJI() {
        return this.LJIILL;
    }

    public final boolean LJIIL() {
        return this.LJIILLIIL;
    }

    public final boolean LJIILIIL() {
        return this.LJIILIIL;
    }

    public C1143210fkK() {
        this("", 0, null, null, null, null, null, null, null, null, null, null, true, false, null, false, false, null, 0L, 0L, null, null, 0.0d);
    }

    public C1143210fkK(String popUpKey, int i, ButtonInfo buttonInfo, ToastInfo toastInfo, String str, String str2, PopupBodyInfo popupBodyInfo, PopupBodyExtraInfo popupBodyExtraInfo, JsonElement jsonElement, C1143180fkH c1143180fkH, LimitInfo limitInfo, C1143260fkP c1143260fkP, boolean z, boolean z2, String str3, boolean z3, boolean z4, String str4, long j, long j2, PopupStruct popupStruct, List<String> list, double d) {
        Intrinsics.checkNotNullParameter(popUpKey, "popUpKey");
        this.LIZ = popUpKey;
        this.LIZIZ = i;
        this.LIZJ = buttonInfo;
        this.LIZLLL = toastInfo;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = popupBodyInfo;
        this.LJII = popupBodyExtraInfo;
        this.LJIIIIZZ = jsonElement;
        this.LJIIIZ = c1143180fkH;
        this.LJIIJ = limitInfo;
        this.LJIIJJI = c1143260fkP;
        this.LJIIL = z;
        this.LJIILIIL = z2;
        this.LJIILJJIL = str3;
        this.LJIILL = z3;
        this.LJIILLIIL = z4;
        this.LJIIZILJ = str4;
        this.LJIJ = j;
        this.LJIJI = j2;
        this.LJIJJ = popupStruct;
        this.LJIJJLI = list;
        this.LJIL = d;
    }
}
