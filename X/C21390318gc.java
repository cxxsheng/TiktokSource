package X;

import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.JsonObject;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21390318gc extends TTVNetClient {
    public final IAdCommonApi LIZ;
    public Call<String> LIZIZ;

    public C21390318gc() {
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
        this.LIZ = iAdNetworkDepend != null ? iAdNetworkDepend.LIZ() : null;
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public final void cancel() {
        Call<String> call;
        Call<String> call2 = this.LIZIZ;
        if (call2 != null && !call2.isCanceled() && (call = this.LIZIZ) != null) {
            call.cancel();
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
    public final void startTask(final String str, Map<String, String> map, JSONObject jSONObject, int i, final TTVNetClient.CompletionListener completionListener) {
        String strAddCommonParams;
        List<Header> listLIZIZ;
        Call<String> callDoGet;
        String strAddCommonParams2;
        List<Header> listLIZIZ2;
        JsonObject jsonObjectLIZ;
        IAdCommonApi iAdCommonApi = this.LIZ;
        if (iAdCommonApi == null) {
            if (completionListener != null) {
                completionListener.onCompletion(null, new Error(str, -1, "mNetworkApi is null"));
                return;
            }
            return;
        }
        if (i == 1) {
            IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
            if (iAdNetworkDepend != null) {
                strAddCommonParams2 = iAdNetworkDepend.addCommonParams(str, true);
            } else {
                strAddCommonParams2 = null;
            }
            if (map != null) {
                listLIZIZ2 = C0E4M.LIZIZ(map);
            } else {
                listLIZIZ2 = null;
            }
            if (jSONObject != null) {
                jsonObjectLIZ = C0E4M.LIZ(jSONObject);
            } else {
                jsonObjectLIZ = null;
            }
            callDoGet = iAdCommonApi.doPostJson(strAddCommonParams2, jsonObjectLIZ, null, listLIZIZ2, false);
        } else {
            IAdNetworkDepend iAdNetworkDepend2 = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
            if (iAdNetworkDepend2 != null) {
                strAddCommonParams = iAdNetworkDepend2.addCommonParams(str, true);
            } else {
                strAddCommonParams = null;
            }
            if (map != null) {
                listLIZIZ = C0E4M.LIZIZ(map);
            } else {
                listLIZIZ = null;
            }
            callDoGet = iAdCommonApi.doGet(strAddCommonParams, null, listLIZIZ, false);
        }
        this.LIZIZ = callDoGet;
        if (callDoGet != null) {
            callDoGet.enqueue(new Callback<String>() { // from class: X.0Hpl
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    TTVNetClient.CompletionListener completionListener2 = completionListener;
                    if (completionListener2 == null) {
                        return;
                    }
                    completionListener2.onCompletion(null, new Error(str, -1, t2.getMessage()));
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (completionListener == null) {
                        return;
                    }
                    if (!response.isSuccessful()) {
                        completionListener.onCompletion(null, new Error(str, response.code(), "http fail"));
                        return;
                    }
                    try {
                        completionListener.onCompletion(new JSONObject(response.body()), null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.vi.AdVideoNetClient$startTask$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        completionListener.onCompletion(null, new Error(str, -1, th.getMessage()));
                    }
                }
            });
        }
    }
}
