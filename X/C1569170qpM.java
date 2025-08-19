package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.jsonadapter.JsonToStringAdapter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569170qpM {

    @SerializedName("ad_extra_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LIZ;

    @SerializedName("need_log_click")
    public boolean LIZIZ = true;

    @SerializedName("refer")
    public String LIZJ;

    @SerializedName("tag")
    public String LIZLLL;

    @SerializedName("forbidden_open_3rd_app")
    public boolean LJ;

    @SerializedName("product_id")
    public String LJFF;

    @SerializedName("locallife_live_params")
    public String LJI;

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        if (!TextUtils.isEmpty(this.LIZ)) {
            try {
                return JSONObjectProtectorUtils.getString(new JSONObject(this.LIZ), "click_type");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.but.lyn128", "getClickType", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }

    public final void LJIIIIZZ(boolean z) {
        this.LJ = z;
    }

    public final void LJIIIZ(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJIIJ(String str) {
        this.LJFF = str;
    }

    public final void LJIIJJI(String str) {
        this.LIZJ = str;
    }

    public final void LJIIL(String str) {
        this.LIZLLL = str;
    }
}
