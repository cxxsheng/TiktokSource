package X;

import O.O;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ug.sdk.luckycat.base.network.CommonApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0gDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161520gDr {
    public static void LIZ() {
        if (LuckyCatConfigManager.getInstance().isDebug() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            throw new IllegalThreadStateException("不能在主线程使用同步方式请求网络");
        }
    }

    public static SsResponse<String> LIZJ(String str, List<Header> list) {
        LIZ();
        return LIZIZ(((CommonApi) C1293940jfR.LIZ(CommonApi.class)).getDataForGet(LuckyCatConfigManager.getInstance().addCommonParams(str, true), list, true), str);
    }

    public static SsResponse<String> LIZIZ(Call<String> call, String str) {
        if (call == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            SsResponse<String> ssResponseExecute = call.execute();
            ssResponseExecute.body();
            LJFF(str, ssResponseExecute, null);
            return ssResponseExecute;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ba.n.NetworkWrapper", "exe", "java/lang/Exception", ProfileManager.VERSION);
            LJFF(str, null, e);
            e.toString();
            throw e;
        }
    }

    public static SsResponse<String> LIZLLL(String str, String str2, List<Header> list) {
        LIZ();
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return LIZIZ(((CommonApi) C1293940jfR.LIZ(CommonApi.class)).getDataForPost(LuckyCatConfigManager.getInstance().addCommonParams(str, true), new TypedByteArray("application/json; charset=UTF-8", str2.getBytes("utf-8"), new String[0]), list), str);
    }

    public static String LJ(String str, String str2, String str3) {
        String strC = "";
        try {
            int appId = LuckyCatConfigManager.getInstance().getAppId();
            strC = O.C("BridgeNetworkRequest/", str, " aid/", Integer.valueOf(appId), "/", LuckyCatConfigManager.getInstance().getAppInfo().LIZIZ, "/Android/", LuckyCatConfigManager.getInstance().getAppInfo().LIZJ, "/", str2, "/-1 ", Uri.parse(str3).buildUpon().clearQuery().build().toString());
            C1160410gC4.LIZJ("getSecurityArgusValue", strC);
            return strC;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ba.n.NetworkWrapper", "getSecurityArgusValue", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("getSecurityArgusValue", O.C("error=", e.getMessage()));
            return strC;
        }
    }

    public static void LJFF(String str, SsResponse<String> ssResponse, Exception exc) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("source", "luckycat");
            jSONObject.put("url", str);
            Uri uri = Uri.parse(str);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
            jSONObject.put("host", uri.getHost());
            int i = 0;
            if (ssResponse != null) {
                jSONObject.put("success", 1);
                Response responseRaw = ssResponse.raw();
                jSONObject.put("status_code", responseRaw.getStatus());
                JSONObject jSONObject3 = new JSONObject(ssResponse.body());
                int iOptInt = jSONObject3.optInt("err_no", -1);
                if (iOptInt == 0) {
                    i = 1;
                }
                jSONObject.put("server_success", i);
                jSONObject.put("server_err_num", iOptInt);
                jSONObject.put("server_error_msg", jSONObject3.optString("err_tips"));
                for (Header header : responseRaw.getHeaders()) {
                    if (header != null) {
                        jSONObject2.put(header.getName(), header.getValue());
                    }
                }
            } else {
                jSONObject.put("success", 0);
                jSONObject.put("error_code", C0HP5.LIZ(LuckyCatConfigManager.getInstance().getAppContext(), exc));
                jSONObject.put("error_msg", exc.getMessage());
            }
            C1158560g95.onMonitorEvent("luckydog_network_request", 0, null, jSONObject, null, jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ba.n.NetworkWrapper", "onNetworkRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }
}
