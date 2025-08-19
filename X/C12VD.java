package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12VD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VD {
    public long LIZ;
    public String LIZIZ = "";
    public boolean LIZJ;
    public C12VH LIZLLL;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("cid", Long.valueOf(this.LIZ));
            jSONObject.putOpt("group_id", 0L);
            jSONObject.putOpt("is_ad", Boolean.TRUE);
            jSONObject.putOpt("log_extra", this.LIZIZ);
            jSONObject.putOpt("open_url", "");
            jSONObject.putOpt(Constants.PACKAGE_NAME, "");
            jSONObject.putOpt("raw_back_url", "");
            jSONObject.putOpt("is_from_landing_page", Boolean.valueOf(this.LIZJ));
            Boolean bool = Boolean.FALSE;
            jSONObject.putOpt("is_auto_jump", bool);
            jSONObject.putOpt("is_blocked", bool);
            jSONObject.putOpt("in_auto_allow_list", bool);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.dat.ba.mo.applink.AdAppLinkModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
