package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.cloudservice.TTSccCloudService;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19839312d2 implements InterfaceC19838312cs {
    public final long LIZ;
    public final long LIZIZ;
    public long LIZJ;

    public C19839312d2(long j) {
        this.LIZ = -1L;
        this.LIZ = j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        this.LIZIZ = jCurrentTimeMillis;
    }

    @Override // X.InterfaceC19838312cs
    public final void LIZIZ(C19838012cp c19838012cp) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.LIZJ = System.currentTimeMillis();
        C21704119q8.LIZIZ("cloudservice", "onFail");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("err_code", c19838012cp.LIZJ);
            jSONObject.put("err_msg", c19838012cp.LIZLLL);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.TTSccCloudService$CSRequestListener", "ofa", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("cloudservice", "onFail, get response json error");
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        TTSccCloudService.LIZIZ(false, TTSccCloudService.RequestError.NETWORK_ERROR.getCode(), "error", this.LIZ, this.LIZJ - this.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        EventType eventType = EventType.SCC_CLOUD_SERVICE_SAFEBROWSING;
        long j = this.LIZJ;
        C19839412d3.LIZ(eventType, c19838012cp, j - this.LIZIZ, j - TTWebContext.getInstance().LJIIIZ);
    }

    @Override // X.InterfaceC19838312cs
    public final void LIZ(C19838012cp c19838012cp) throws JSONException {
        String str;
        List<String> list;
        this.LIZJ = System.currentTimeMillis();
        TTSccCloudService.RequestError requestError = TTSccCloudService.RequestError.SERVER_ERROR;
        int code = requestError.getCode();
        String strOptString = "error";
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        try {
            JSONObject jSONObject = new JSONObject(new String(c19838012cp.LIZIZ));
            code = jSONObject.optInt("code", requestError.getCode());
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            strOptString = jSONObject2.optString("label", "");
            Map<String, List<String>> map = c19838012cp.LJ;
            if (map != null && !map.isEmpty() && ((((list = c19838012cp.LJ.get("X-Tt-Logid")) != null && !list.isEmpty()) || (list = c19838012cp.LJ.get("x-tt-logid")) != null) && !list.isEmpty())) {
                str = list.get(0);
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            jSONObject2.put("scc_logid", str);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.TTSccCloudService$CSRequestListener", "osu", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("cloudservice", "onSuccess, get response json error");
        }
        TTSccCloudService.LIZIZ(true, code, strOptString, this.LIZ, this.LIZJ - this.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        EventType eventType = EventType.SCC_CLOUD_SERVICE_SAFEBROWSING;
        long j = this.LIZJ;
        C19839412d3.LIZ(eventType, c19838012cp, j - this.LIZIZ, j - TTWebContext.getInstance().LJIIIZ);
    }
}
