package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12VH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VH {
    public String LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LIZLLL;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("adv_id", "");
            jSONObject.putOpt("page_url", "");
            jSONObject.putOpt("site_id", "");
            jSONObject.putOpt("wc_miniapp_sdk", "");
            jSONObject.putOpt("wc_skip_type", 1);
            jSONObject.putOpt("wc_open_method", 1);
            jSONObject.putOpt("wc_app_type", 1);
            jSONObject.putOpt("log_extra", this.LIZ);
            jSONObject.putOpt("user_name", this.LIZIZ);
            jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZJ);
            jSONObject.putOpt("mini_program_type", Integer.valueOf(this.LIZLLL));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.dat.ba.mo.applink.WechatLinkModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
