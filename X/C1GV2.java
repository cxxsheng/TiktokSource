package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GV2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GV2 {
    public static volatile C1GV2 LJ;
    public C1GV3 LIZ;
    public Context LIZIZ;
    public final C119P LIZJ = new Object() { // from class: X.119P
    };
    public String LIZLLL;

    public static C1GV2 LIZLLL() {
        if (LJ == null) {
            synchronized (C1GV2.class) {
                if (LJ == null) {
                    LJ = new C1GV2();
                }
            }
        }
        return LJ;
    }

    public static HashMap LIZJ(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "direct_click";
        } else {
            str = "two_step_click";
        }
        map.put("from", str);
        map.put("sdk_name", "smartphone_ad");
        map.put("sdk_version", "1.1.11");
        return map;
    }

    public final boolean LJ(String str) {
        Context context;
        if (!TextUtils.isEmpty(str) && (context = this.LIZIZ) != null) {
            C0HJD.LIZIZ(context, str);
            return true;
        }
        return false;
    }

    public static JSONArray LIZIZ(long j) throws JSONException {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("at", "13");
            jSONObject.putOpt("et", "13");
            jSONObject.putOpt("ts", Long.valueOf(j));
            jSONArray.put(jSONObject);
            return jSONArray;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneManager", "constructBehaviors", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONArray;
        }
    }

    public static void LIZ(HashMap map, JSONObject jSONObject) throws JSONException {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (entry != null) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (!TextUtils.isEmpty(str) && value != null) {
                                jSONObject.putOpt(str, value);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneManager", "addExtraNetParams", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C1GV4 r7, X.C1295430jhq r8) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GV2.LJFF(X.1GV4, X.0jhq):void");
    }

    public final void LJI(final C1GV4 c1gv4, HashMap<String, String> map, String str, final long j) {
        ((IAdCommonApi) ((IAdNetworkDepend) BDASdkServiceManager.LIZ(IAdNetworkDepend.class)).LIZIZ(IAdCommonApi.class, C119B.LIZLLL)).doPostJson(String.format("%s?k=%s", "tfe/route/clue/meta/smart-phone/get-virtual-number", c1gv4.LIZ.LJ), GsonProtectorUtils.parse(new JsonParser(), str).getAsJsonObject(), null, C0E4M.LIZIZ(map), false).enqueue(new Callback<String>() { // from class: X.1GPs
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<String> call, Throwable th) throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                try {
                    new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneManager$3", "ofai1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
                this.c.LJFF(c1gv4, null);
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<String> call, SsResponse<String> ssResponse) throws JSONException {
                if (ssResponse != null && ssResponse.isSuccessful()) {
                    C1295430jhq c1295430jhq = new C1295430jhq(ssResponse.body(), ssResponse.code());
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    try {
                        new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneManager$3", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
                    this.c.LJFF(c1gv4, c1295430jhq);
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                try {
                    new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis2));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ad.sma15.SmartPhoneManager$3", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
                this.c.LJFF(c1gv4, null);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.app.Activity r20, X.AnonymousClass1198 r21, boolean r22, X.C1GV7 r23) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GV2.LJII(android.app.Activity, X.1198, boolean, X.1GV7):void");
    }
}
