package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XF implements C11Z4 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ = true;
    public boolean LJIIJ;
    public String LJIIJJI;
    public transient Object LJIIL;
    public JSONObject LJIILIIL;
    public JSONObject LJIILJJIL;
    public boolean LJIILL;
    public JSONObject LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // X.C11Z4
    public final JSONObject getAppPkgInfo() {
        return this.LJIILLIIL;
    }

    @Override // X.C11Z4
    public final int getDownloadScene() {
        return this.LJIIIIZZ;
    }

    @Override // X.C11Z4
    public final String getRefer() {
        return this.LJIIJJI;
    }

    @Override // X.C11Z4
    public final boolean hasShowPkgInfo() {
        return this.LJIILL;
    }

    public final JSONObject LIZ() throws JSONException {
        int i;
        int i2;
        int i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("click_button_tag", this.LIZ);
            jSONObject.putOpt("click_item_tag", this.LIZIZ);
            jSONObject.putOpt("click_label", this.LIZJ);
            jSONObject.putOpt("click_start_label", this.LIZLLL);
            jSONObject.putOpt("click_continue_label", this.LJFF);
            jSONObject.putOpt("click_pause_label", this.LJ);
            jSONObject.putOpt("click_install_label", this.LJI);
            jSONObject.putOpt("storage_deny_label", this.LJII);
            jSONObject.putOpt("refer", this.LJIIJJI);
            jSONObject.putOpt("download_scene", Integer.valueOf(this.LJIIIIZZ));
            int i4 = 1;
            if (this.LJIIIZ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("enable_click_event", Integer.valueOf(i));
            if (this.LJIIJ) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("enable_v3_event", Integer.valueOf(i2));
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, this.LJIILIIL);
            jSONObject.putOpt("params_json", this.LJIILJJIL);
            jSONObject.putOpt("extra_event_object", this.LJIIL);
            jSONObject.putOpt("ad_extra_data_object", null);
            if (this.LJIILL) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("has_shown_pkg_info", Integer.valueOf(i3));
            jSONObject.putOpt("app_pkg_info", this.LJIILLIIL);
            if (!this.LJIIZILJ) {
                i4 = 0;
            }
            jSONObject.putOpt("default_event_config_sign", Integer.valueOf(i4));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.do.AppDownloadEventConfig", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "AdDownloadEventConfig toJson");
            return jSONObject;
        }
    }
}
