package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0Hpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457320Hpn extends TTVNetClient {
    public final INetworkApi LIZ = (INetworkApi) RetrofitUtils.createSsService("https://vod-urls.bytedanceapi.com", INetworkApi.class);
    public Call<String> LIZIZ;

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public final void cancel() {
        Call<String> call = this.LIZIZ;
        if (call != null && !call.isCanceled()) {
            this.LIZIZ.cancel();
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public final void startTask(String str, TTVNetClient.CompletionListener completionListener) {
        startTask(str, null, completionListener);
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public final void startTask(String str, Map<String, String> map, TTVNetClient.CompletionListener completionListener) {
        startTask(str, map, (JSONObject) null, 0, completionListener);
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public final void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, final TTVNetClient.CompletionListener completionListener) {
        if (this.LIZ == null) {
            if (completionListener != null) {
                completionListener.onCompletion(null, new Error(str, -1, "mNetworkApi is null"));
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
            final String str2 = (String) url.first;
            String str3 = (String) url.second;
            LinkedList linkedList = new LinkedList();
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    linkedList.add(new Header(entry.getKey(), entry.getValue()));
                }
            }
            if (i == 1) {
                HashMap map2 = new HashMap();
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject.optString(next));
                    }
                }
                this.LIZIZ = this.LIZ.doPost(20480, str3, linkedHashMap, map2, linkedList, null);
            } else {
                this.LIZIZ = this.LIZ.doGet(true, 20480, str3, linkedHashMap, linkedList, null);
            }
            this.LIZIZ.enqueue(new Callback<String>() { // from class: X.0Hpm
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    TTVNetClient.CompletionListener completionListener2 = completionListener;
                    if (completionListener2 == null) {
                        return;
                    }
                    completionListener2.onCompletion(null, new Error(str2, -1, th.getMessage()));
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                    TTVNetClient.CompletionListener completionListener2 = completionListener;
                    if (completionListener2 == null) {
                        return;
                    }
                    if (ssResponse == null) {
                        completionListener2.onCompletion(null, new Error(str2, -1, "null response"));
                        return;
                    }
                    if (!ssResponse.isSuccessful()) {
                        completionListener.onCompletion(null, new Error(str2, ssResponse.code(), "http fail"));
                        return;
                    }
                    try {
                        completionListener.onCompletion(new JSONObject(ssResponse.body()), null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.n.ExcitingVideoNetClient$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        completionListener.onCompletion(null, new Error(str2, -1, e.toString()));
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.n.ExcitingVideoNetClient", "startTask", "java/lang/Exception", ProfileManager.VERSION);
            if (completionListener == null) {
                return;
            }
            completionListener.onCompletion(null, new Error("", -1, e.getMessage()));
        }
    }
}
