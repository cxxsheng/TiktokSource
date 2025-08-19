package X;

import android.content.Context;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qtb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571800qtb extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final /* synthetic */ IJsBridgeMethod a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1571800qtb(IJsBridgeMethod iJsBridgeMethod) {
        this.a = iJsBridgeMethod;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, final CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.handle(params, new IJsBridge() { // from class: X.0qtc
            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
            public final Context getContext() {
                return context.getContext();
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
            public final void invokeJsCallback(JSONObject jSONObject2) {
                this.finishWithResult(jSONObject2);
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
            public final void sendJsEvent(String str, JSONObject jSONObject2) {
                context.sendJsEvent(str, jSONObject2);
            }
        });
    }
}
