package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.settings.HostAppConfig;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.route.IRouteRequestCallback;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155650g4O implements IRouteRequestCallback, IOpenSchemaCallback {
    public final IOpenSchemaCallback LIZ;
    public LuckyRouteRequest LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.ug.sdk.route.IRouteRequestCallback, com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback
    public final void onSuccess() throws JSONException {
        IOpenSchemaCallback iOpenSchemaCallback = this.LIZ;
        if (iOpenSchemaCallback != null) {
            iOpenSchemaCallback.onSuccess();
        }
        LIZ(null, true);
        HashMap map = new HashMap();
        map.put("url", this.LIZIZ.getUrl());
        map.put("is_async", Boolean.valueOf(this.LIZIZ.isAsync));
        String str = this.LIZIZ.originUrl;
        C1155670g4Q c1155670g4Q = new C1155670g4Q();
        c1155670g4Q.LIZIZ("schema", str);
        HashMap map2 = new HashMap();
        map2.putAll(map);
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("RouteALog", "ug route success", map2, c1155670g4Q);
    }

    public C1155650g4O(IOpenSchemaCallback iOpenSchemaCallback) {
        this.LIZ = iOpenSchemaCallback;
    }

    @Override // com.bytedance.ug.sdk.route.IRouteRequestCallback, com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback
    public final void onFail(String str) throws JSONException {
        IOpenSchemaCallback iOpenSchemaCallback = this.LIZ;
        if (iOpenSchemaCallback != null) {
            iOpenSchemaCallback.onFail(str);
        }
        LIZ(str, false);
        String str2 = this.LIZIZ.originUrl;
        C1155670g4Q c1155670g4Q = new C1155670g4Q();
        c1155670g4Q.LIZIZ("schema", str2);
        HashMap map = new HashMap();
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("RouteALog", str, map, c1155670g4Q);
    }

    public final void LIZ(String str, boolean z) throws JSONException {
        int i;
        LuckyRouteRequest luckyRouteRequest = this.LIZIZ;
        if (luckyRouteRequest != null && !this.LIZJ) {
            String url = luckyRouteRequest.getUrl();
            long jCurrentTimeMillis = System.currentTimeMillis();
            LuckyRouteRequest luckyRouteRequest2 = this.LIZIZ;
            long j = jCurrentTimeMillis - luckyRouteRequest2.requestTimeMillis;
            String str2 = luckyRouteRequest2.originUrl;
            synchronized (C777990UXa.class) {
                i = 0;
                if (C777990UXa.LIZIZ) {
                    C777990UXa.LIZIZ = false;
                    List<String> listLIZ = HostAppConfig.LIZ();
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) listLIZ;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        ((ArrayList) C777990UXa.LIZ).add(arrayList.get(i2));
                        i2++;
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str2)) {
                    Uri uri = Uri.parse(str2);
                    jSONObject.put("origin_schema_host", uri.getHost());
                    jSONObject.put("origin_schema_path", uri.getPath());
                    int i3 = 0;
                    while (true) {
                        try {
                            List<String> list = C777990UXa.LIZ;
                            if (i3 >= ((ArrayList) list).size()) {
                                break;
                            }
                            String str3 = (String) ((ArrayList) list).get(i3);
                            if (str3 != null) {
                                String queryParameter = uri.getQueryParameter(str3);
                                if (queryParameter == null) {
                                    queryParameter = "";
                                }
                                jSONObject.put(str3, queryParameter);
                            }
                            i3++;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.rou.RouteEventReporter", "reportRouteEvent", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            LuckyDogALog.e("RouteEventReporter", e.getMessage());
                        }
                    }
                }
                if (!TextUtils.isEmpty(url)) {
                    Uri uri2 = Uri.parse(url);
                    jSONObject.put("final_schema_host", uri2.getHost());
                    jSONObject.put("final_schema_path", uri2.getPath());
                }
                jSONObject.put("duration", j);
                jSONObject.put("url", str2);
                jSONObject.put("target", url);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
                if (z) {
                    i = 1;
                }
                jSONObject.put("handle", i);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.rou.RouteEventReporter", "reportRouteEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            LuckyDogAppLog.onAppLogEvent("ug_sdk_luckyservice_handle", jSONObject);
            this.LIZJ = true;
        }
    }
}
