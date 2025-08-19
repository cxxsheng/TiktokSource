package X;

import android.view.View;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameECAdCallbackWrapper;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.ECAdCallbackManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330081G2p implements IJavaMethod {
    public static final /* synthetic */ int b = 0;
    public final MiniGameECAdCallbackWrapper a;

    public C2330081G2p(DMTJsBridge jsBridge) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        ECAdCallbackManager eCAdCallbackManager = ECAdCallbackManager.INSTANCE;
        MiniGameECAdCallbackWrapper callback = eCAdCallbackManager.getCallback();
        this.a = callback;
        if (callback != null) {
            eCAdCallbackManager.setCallback(null);
        }
        jsBridge.getWebView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1G2q
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                MiniGameECAdCallbackWrapper miniGameECAdCallbackWrapper = this.a.a;
                if (miniGameECAdCallbackWrapper != null) {
                    miniGameECAdCallbackWrapper.onLandingPageClosed();
                }
            }
        });
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        MiniGameECAdCallbackWrapper miniGameECAdCallbackWrapper = this.a;
        if (miniGameECAdCallbackWrapper != null) {
            if (jsMsg != null) {
                jSONObject2 = jsMsg.params;
            } else {
                jSONObject2 = null;
            }
            miniGameECAdCallbackWrapper.onReward(jSONObject2);
            if (jSONObject != null) {
                jSONObject.putOpt("code", 1);
                return;
            }
            return;
        }
        if (jSONObject == null) {
            return;
        }
        jSONObject.putOpt("code", 0);
    }
}
