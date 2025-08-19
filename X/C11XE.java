package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XE implements C11Z1 {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public JSONObject LJI;
    public boolean LJIIIIZZ;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJII = true;
    public boolean LJIIIZ = true;
    public boolean LJIIJ = true;
    public boolean LJIIJJI = true;
    public boolean LJIILJJIL = true;
    public String LJIJ = "";
    public String LJIJI = "";

    @Override // X.C11Z1
    public final void LIZ() {
        this.LIZ = 1;
    }

    @Override // X.C11Z1
    public final void LIZIZ() {
        this.LJIIIZ = false;
    }

    @Override // X.C11Z1
    public final boolean enableNewActivity() {
        return this.LJIIIZ;
    }

    @Override // X.C11Z1
    public final String getBizParamsJson() {
        return this.LJIJI;
    }

    @Override // X.C11Z1
    public final String getCertId() {
        return this.LJIJ;
    }

    @Override // X.C11Z1
    public final int getLinkMode() {
        return this.LIZ;
    }

    public final JSONObject LIZJ() throws JSONException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("link_mode", Integer.valueOf(this.LIZ));
            jSONObject.putOpt("download_mode", Integer.valueOf(this.LIZIZ));
            int i14 = 1;
            if (this.LIZJ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("enable_back_dialog", Integer.valueOf(i));
            if (this.LIZLLL) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.putOpt("add_to_manage", Integer.valueOf(i2));
            if (this.LJ) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.putOpt("use_new_webview", Integer.valueOf(i3));
            jSONObject.putOpt("intercept_flag", Integer.valueOf(this.LJFF));
            if (this.LJII) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.putOpt("enable_show_compliance_dialog", Integer.valueOf(i4));
            if (this.LJIIIIZZ) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            jSONObject.putOpt("is_auto_download_on_card_show", Integer.valueOf(i5));
            jSONObject.putOpt(MiPushMessage.KEY_EXTRA, this.LJI);
            if (this.LJIIIZ) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.putOpt("enable_new_activity", Integer.valueOf(i6));
            if (this.LJIIJ) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            jSONObject.putOpt("enable_ah", Integer.valueOf(i7));
            if (this.LJIIJJI) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            jSONObject.putOpt("enable_am", Integer.valueOf(i8));
            if (this.LJIIL) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            jSONObject.putOpt("enable_compliance_dialog_in_feed", Integer.valueOf(i9));
            if (this.LJIILIIL) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            jSONObject.putOpt("enable_download_handler_taskkey", Integer.valueOf(i10));
            if (this.LJIILJJIL) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            jSONObject.putOpt("enable_oppo_auto_download", Integer.valueOf(i11));
            if (this.LJIILL) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            jSONObject.putOpt("enable_click_start_opt_for_game_union", Integer.valueOf(i12));
            if (this.LJIILLIIL) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            jSONObject.putOpt("enable_special_show_compliance_dialog", Integer.valueOf(i13));
            if (!this.LJIIZILJ) {
                i14 = 0;
            }
            jSONObject.putOpt("default_controller_sign", Integer.valueOf(i14));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.do.AppDownloadController", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "AdDownloadController toJson");
            return jSONObject;
        }
    }
}
