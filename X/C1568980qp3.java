package X;

import android.content.Context;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568980qp3 extends BaseStatefulMethod<JSONObject, Object> implements JsDownloadListener {
    public CallContext a;
    public IJsAppDownloadManager b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a = null;
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
    public final void sendJsMsg(String str, JSONObject jSONObject) {
        CallContext callContext = this.a;
        if (callContext != null) {
            callContext.sendJsEvent(str, jSONObject);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        IJsAppDownloadManager iJsAppDownloadManager;
        IJsAppDownloadManager iJsAppDownloadManager2;
        IJsAppDownloadManager iJsAppDownloadManager3;
        IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        if (this.b == null) {
            IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
            if (impl != null) {
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iJsAppDownloadManagerCreateBridgeDownloadHandler = impl.createBridgeDownloadHandler(context2, this);
            } else {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = null;
            }
            this.b = iJsAppDownloadManagerCreateBridgeDownloadHandler;
        }
        String strOptString = params.optString("func");
        if (params.optJSONObject("data") != null && strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 560902201) {
                if (iHashCode != 1025142304) {
                    if (iHashCode == 1512082126 && strOptString.equals("ext_webcast_download_app_ad") && (iJsAppDownloadManager3 = this.b) != null) {
                        iJsAppDownloadManager3.download(context.getContext(), params);
                        return;
                    }
                    return;
                }
                if (!strOptString.equals("ext_webcast_subscribe_app_ad") || (iJsAppDownloadManager2 = this.b) == null) {
                    return;
                }
                iJsAppDownloadManager2.subscribe(context.getContext(), params);
                return;
            }
            if (!strOptString.equals("ext_webcast_unsubscribe_app_ad") || (iJsAppDownloadManager = this.b) == null) {
                return;
            }
            iJsAppDownloadManager.unSubscribe(params);
        }
    }
}
