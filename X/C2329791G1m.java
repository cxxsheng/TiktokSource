package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329791G1m {
    public int LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public long LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;
    public JSONObject LJIL;
    public String LJJ;
    public String LJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobileDataStatus{statusCode=");
        sb.append(this.LIZ);
        sb.append(", prompt='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", hasOrderedFlowService=");
        sb.append(this.LIZJ);
        sb.append(", orderType=");
        sb.append(this.LIZLLL);
        sb.append(", isSupportOrder=");
        sb.append(this.LJ);
        sb.append(", remainFlow=");
        sb.append(this.LJFF);
        sb.append(", threshold=");
        sb.append(this.LJI);
        sb.append(", orderFlowButtonTips='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append(", orderFlowButtonStyle='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append(", flowReminderMsg='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", flowReminderColor='");
        sb.append(this.LJIIJ);
        sb.append('\'');
        sb.append(", continuePlayButtonTips='");
        sb.append(this.LJIIJJI);
        sb.append('\'');
        sb.append(", continuePlayButtonStyle='");
        sb.append(this.LJIIL);
        sb.append('\'');
        sb.append(", showPopup=");
        sb.append(this.LJIILIIL);
        sb.append(", noPopupDuration=");
        sb.append(this.LJIILJJIL);
        sb.append(", cacheTime=");
        sb.append(this.LJIILL);
        sb.append(", currentTime=");
        sb.append(this.LJIILLIIL);
        sb.append(", source='");
        sb.append(this.LJIIZILJ);
        sb.append('\'');
        sb.append(", ip='");
        sb.append(this.LJIJ);
        sb.append('\'');
        sb.append(", hasGetDataStatusSuccess=");
        sb.append(this.LJIJI);
        sb.append(", showFreeUserToast=");
        sb.append(this.LJIJJ);
        sb.append(", noToastDuration=");
        sb.append(this.LJIJJLI);
        sb.append(", freeUserToastMessage=");
        sb.append(this.LJIL);
        sb.append(", experimentData='");
        sb.append(this.LJJ);
        sb.append('\'');
        sb.append(", orderUrl='");
        sb.append(this.LJJI);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C2329791G1m LIZ(String str) {
        C2329791G1m c2329791G1m = new C2329791G1m();
        JSONObject jSONObject = new JSONObject(str);
        c2329791G1m.LIZ = jSONObject.optInt("status_code");
        c2329791G1m.LIZIZ = jSONObject.optString("prompt");
        c2329791G1m.LIZJ = jSONObject.optBoolean("is_order_flow", false);
        c2329791G1m.LIZLLL = jSONObject.optInt("order_type");
        c2329791G1m.LJ = jSONObject.optBoolean("is_support");
        c2329791G1m.LJFF = jSONObject.optLong("flow");
        c2329791G1m.LJI = jSONObject.optInt("threshold");
        c2329791G1m.LJII = jSONObject.optString("order_flow_button");
        c2329791G1m.LJIIIIZZ = jSONObject.optString("order_flow_button_style");
        c2329791G1m.LJIIIZ = jSONObject.optString("flow_reminder_msg");
        c2329791G1m.LJIIJ = jSONObject.optString("flow_reminder_color");
        c2329791G1m.LJIIJJI = jSONObject.optString("continue_play_button");
        c2329791G1m.LJIIL = jSONObject.optString("continue_play_button_style");
        c2329791G1m.LJIILIIL = jSONObject.optBoolean("show_popup");
        c2329791G1m.LJIILJJIL = jSONObject.optInt("no_popup_duration");
        c2329791G1m.LJIILL = jSONObject.optLong("cache_time");
        c2329791G1m.LJIILLIIL = jSONObject.optLong("current_time");
        c2329791G1m.LJIIZILJ = jSONObject.optString("source");
        c2329791G1m.LJIJ = jSONObject.optString("ip");
        c2329791G1m.LJIJI = jSONObject.optBoolean("has_get_mobile_status_success");
        c2329791G1m.LJIJJ = jSONObject.optBoolean("show_freeflow_toast");
        c2329791G1m.LJIJJLI = jSONObject.optInt("no_toast_duration");
        String strOptString = jSONObject.optString("freeflow_toast_msg");
        try {
            if (!TextUtils.isEmpty(strOptString)) {
                c2329791G1m.LJIL = new JSONObject(strOptString);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ent1.MobileDataStatus", "setFreeUserToastMessage", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c2329791G1m.LJJ = jSONObject.optString("experiments");
        c2329791G1m.LJJI = jSONObject.optString("order_flow_url");
        return c2329791G1m;
    }
}
