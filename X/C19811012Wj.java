package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19811012Wj {
    public static final /* synthetic */ int LJIIJ = 0;
    public String LJI;
    public int LJIIIZ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LIZLLL = 1;
    public int LJ = 1;
    public int LJFF = 1;
    public String LJII = "";
    public String LJIIIIZZ = "";

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("adv_id", this.LIZ);
            jSONObject.putOpt("page_url", "");
            jSONObject.putOpt("site_id", this.LIZIZ);
            jSONObject.putOpt("wc_miniapp_sdk", this.LIZJ);
            jSONObject.putOpt("wc_skip_type", Integer.valueOf(this.LIZLLL));
            jSONObject.putOpt("wc_open_method", Integer.valueOf(this.LJ));
            jSONObject.putOpt("wc_app_type", Integer.valueOf(this.LJFF));
            jSONObject.putOpt("log_extra", this.LJI);
            jSONObject.putOpt("user_name", this.LJII);
            jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LJIIIIZZ);
            jSONObject.putOpt("mini_program_type", Integer.valueOf(this.LJIIIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.api.applink.WechatLinkModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
