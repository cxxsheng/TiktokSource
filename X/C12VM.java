package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12VM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VM {
    public String LJII;
    public int LJIIJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public int LJ = 1;
    public int LJFF = 1;
    public int LJI = 1;
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("adv_id", this.LIZ);
            jSONObject.putOpt("page_url", this.LIZIZ);
            jSONObject.putOpt("site_id", this.LIZJ);
            jSONObject.putOpt("wc_miniapp_sdk", this.LIZLLL);
            jSONObject.putOpt("wc_skip_type", Integer.valueOf(this.LJ));
            jSONObject.putOpt("wc_open_method", Integer.valueOf(this.LJFF));
            jSONObject.putOpt("wc_app_type", Integer.valueOf(this.LJI));
            jSONObject.putOpt("log_extra", this.LJII);
            jSONObject.putOpt("user_name", this.LJIIIIZZ);
            jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LJIIIZ);
            jSONObject.putOpt("mini_program_type", Integer.valueOf(this.LJIIJ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.WechatLinkModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("wechatModel toJson", e);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
