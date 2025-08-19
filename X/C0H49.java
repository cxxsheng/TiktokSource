package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H49, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H49 extends C0H46 {
    public static String LJI = "";
    public final int LJFF;

    @Override // X.C0H46
    public final void LIZ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LJ.cancel();
    }

    @Override // X.C0H46
    public final void LIZLLL() throws SecurityException {
        StringBuilder sb = new StringBuilder();
        synchronized (C0H44.class) {
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(LJI);
        sb2.append("/q?host=");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(this.LIZJ);
        String string = sb.toString();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("http dns parse url is");
            sb3.append(string);
            TTVideoEngineLog.d("HTTPDNS", StringBuilderCache.release(sb3));
        }
        for (Method method : this.LJ.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.LJ.startTask(string, (Map<String, String>) null, (JSONObject) null, 0, new TTVNetClient.CompletionListener() { // from class: X.0H4A
                    @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                    public final void onCompletion(JSONObject jSONObject, Error error) throws JSONException {
                        this.LIZ.LJ(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.LJ.startTask(string, null, new TTVNetClient.CompletionListener() { // from class: X.0H4B
            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public final void onCompletion(JSONObject jSONObject, Error error) throws JSONException {
                this.LIZ.LJ(jSONObject, error);
            }
        });
    }

    public final void LJ(JSONObject jSONObject, Error error) throws JSONException {
        if (error != null) {
            error.domain = "kTTVideoErrorDomainHTTPDNS";
        } else {
            String str = "TT_";
            if (jSONObject != null && jSONObject.length() != 0) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    if (this.LJFF != 2) {
                        str = "ALI_";
                    }
                    sb.append(str);
                    sb.append("HTTP dns empty");
                    error = new Error("kTTVideoErrorDomainHTTPDNS", -9997, StringBuilderCache.release(sb));
                } else {
                    try {
                        jSONObject.put("time", System.currentTimeMillis());
                        jSONObject.put("dns_type", "httpDNS");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ne.htt3", "han9", "org/json/JSONException", ProfileManager.VERSION);
                        TTVideoEngineLog.d(e);
                    }
                    sendMessage(obtainMessage(3, jSONObject));
                    return;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                if (this.LJFF != 2) {
                    str = "ALI_";
                }
                sb2.append(str);
                sb2.append("HTTP dns empty");
                error = new Error("kTTVideoErrorDomainHTTPDNS", -9997, StringBuilderCache.release(sb2));
            }
        }
        LIZJ(error);
    }

    public C0H49(String str, TTVNetClient tTVNetClient, int i) {
        String str2;
        super(str, tTVNetClient);
        this.LJFF = 2;
        this.LJFF = i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DNS use HTTPDNS");
            if (i == 2) {
                str2 = "_TT";
            } else {
                str2 = "_ALI";
            }
            sb.append(str2);
            TTVideoEngineLog.i("HTTPDNS", StringBuilderCache.release(sb));
        }
    }
}
