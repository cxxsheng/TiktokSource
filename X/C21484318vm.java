package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener;
import com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21484318vm implements IJsBridgeMethod {
    public final String LIZ;
    public final String LIZIZ;
    public final MiniAppHostIpcProvider LIZJ;

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final void handle(final JSONObject jSONObject, final IJsBridge jsBridge) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        C21484418vn c21484418vn = AbsMiniAppLiveServiceImpl.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleJsMessage: func=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        c21484418vn.getClass();
        C21484418vn.LIZ(strRelease);
        this.LIZJ.handleLiveJsBridge(this.LIZ, this.LIZIZ, jSONObject, new MiniAppIpcListener<JSONObject>() { // from class: X.18vl
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener
            public final void onConnectError() throws JSONException {
                C21484418vn c21484418vn2 = AbsMiniAppLiveServiceImpl.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleJsMessage#onConnectError: func=");
                sb2.append(this.LIZ.LIZIZ);
                sb2.append(", params=");
                sb2.append(jSONObject);
                String strRelease2 = StringBuilderCache.release(sb2);
                c21484418vn2.getClass();
                C21484418vn.LIZ(strRelease2);
                IJsBridge iJsBridge = jsBridge;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 0);
                jSONObject2.put("msg", "ipc connect error");
                iJsBridge.invokeJsCallback(jSONObject2);
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener
            public final void onResponse(JSONObject jSONObject2) {
                JSONObject jSONObject3 = jSONObject2;
                C21484418vn c21484418vn2 = AbsMiniAppLiveServiceImpl.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleJsMessage#onResponse: func=");
                sb2.append(this.LIZ.LIZIZ);
                sb2.append(", params=");
                sb2.append(jSONObject);
                sb2.append(", result=");
                sb2.append(jSONObject3);
                String strRelease2 = StringBuilderCache.release(sb2);
                c21484418vn2.getClass();
                C21484418vn.LIZ(strRelease2);
                jsBridge.invokeJsCallback(jSONObject3);
            }
        });
    }

    public C21484318vm(String appId, String methodName, MiniAppHostIpcProvider ipcProvider) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(ipcProvider, "ipcProvider");
        this.LIZ = appId;
        this.LIZIZ = methodName;
        this.LIZJ = ipcProvider;
    }
}
