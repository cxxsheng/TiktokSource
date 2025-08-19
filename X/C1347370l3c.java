package X;

import android.content.Context;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0l3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347370l3c implements IJavaMethod {
    public final /* synthetic */ WeakReference<Context> a;

    public C1347370l3c(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(final JsMsg jsMsg, JSONObject jSONObject) {
        IAvExternalJsBridgeService iAvExternalJsBridgeServiceBridgeService;
        IToolExternalOpenMethod recordOpenMethod;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAvExternalJsBridgeServiceBridgeService = orNull.bridgeService()) != null && (recordOpenMethod = iAvExternalJsBridgeServiceBridgeService.getRecordOpenMethod(this.a)) != null) {
            recordOpenMethod.deal(new IToolExternalOpenMethod.IMsg() { // from class: X.0l3b
                @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod.IMsg
                public final String getFunc() {
                    JsMsg jsMsg2 = jsMsg;
                    if (jsMsg2 != null) {
                        return jsMsg2.func;
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod.IMsg
                public final JSONObject getParams() {
                    JsMsg jsMsg2 = jsMsg;
                    if (jsMsg2 != null) {
                        return jsMsg2.params;
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod.IMsg
                public final void setFunc(String str) {
                    JsMsg jsMsg2 = jsMsg;
                    if (jsMsg2 != null) {
                        jsMsg2.func = str;
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod.IMsg
                public final void setParams(JSONObject jSONObject2) {
                    JsMsg jsMsg2 = jsMsg;
                    if (jsMsg2 != null) {
                        jsMsg2.params = jSONObject2;
                    }
                }
            }, jSONObject);
        }
    }
}
