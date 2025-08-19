package X;

import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21481418vJ implements IJsBridgeMethod {
    public final C21481518vK LIZ;
    public IJsBridge LIZIZ;

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final String getName() {
        return "interceptPreloadEvent";
    }

    public C21481418vJ(C21481518vK embedWebInterceptPreloadManager) {
        Intrinsics.checkNotNullParameter(embedWebInterceptPreloadManager, "embedWebInterceptPreloadManager");
        this.LIZ = embedWebInterceptPreloadManager;
    }

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final void handle(JSONObject jSONObject, IJsBridge jsBridge) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.LIZIZ = jsBridge;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        C21481518vK c21481518vK = this.LIZ;
        if (c21481518vK != null) {
            boolValueOf = Boolean.valueOf(c21481518vK.LIZJ);
        } else {
            boolValueOf = null;
        }
        jSONObject3.put("interceptEvent", boolValueOf);
        jSONObject2.put("__data", jSONObject3);
        jsBridge.invokeJsCallback(jSONObject2);
    }
}
