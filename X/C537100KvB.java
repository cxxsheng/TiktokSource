package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0KvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537100KvB extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C537100KvB(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "fileSelection";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        WebView webView;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        while (true) {
            String url = null;
            if (context != null) {
                if (context instanceof Activity) {
                    final Activity activity = (Activity) context;
                    if (activity != null) {
                        final WeakReference weakReference = new WeakReference(activity);
                        AbstractC530610Kki abstractC530610Kki = new AbstractC530610Kki(weakReference) { // from class: X.0KvE
                            @Override // X.InterfaceC523420KXx
                            public final void LIZIZ(final JSONArray jSONArray) {
                                Activity activity2 = activity;
                                final InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KvF
                                    public CallbackRunnable _d_p;
                                    public final /* synthetic */ int d = 0;
                                    public final /* synthetic */ String e = "uploadFailedImageExceedMaxSize";

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        LIZJ();
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("data", jSONArray);
                                        interfaceC537170KvI.onFailed(this.d, this.e, jSONObject);
                                    }
                                });
                            }

                            @Override // X.InterfaceC523420KXx
                            public final void onSuccess(final JSONArray datas) {
                                Intrinsics.checkNotNullParameter(datas, "datas");
                                Activity activity2 = activity;
                                final InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KvD
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LIZJ();
                                        interfaceC537170KvI.onSuccess(datas, 1, "uploadSuccess");
                                    }
                                });
                            }

                            @Override // X.InterfaceC523420KXx
                            public final void onFailed(final int i, final String msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Activity activity2 = activity;
                                final InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KvH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LIZJ();
                                        interfaceC537170KvI.onFailed(i, msg);
                                    }
                                });
                            }

                            @Override // X.InterfaceC523420KXx
                            public final void LIZ(final int i, final String str, final JSONObject jSONObject) {
                                Activity activity2 = activity;
                                final InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0KvG
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LIZJ();
                                        JSONObject jSONObject2 = jSONObject;
                                        if (jSONObject2 == null) {
                                            interfaceC537170KvI.onFailed(i, str);
                                        } else {
                                            interfaceC537170KvI.onFailed(i, str, jSONObject2);
                                        }
                                    }
                                });
                            }
                        };
                        abstractC530610Kki.f = getContextProviderFactory();
                        abstractC530610Kki.LIZLLL(params);
                        IESJsBridge jsBridge = getJsBridge();
                        if (jsBridge != null && (webView = jsBridge.getWebView()) != null) {
                            url = webView.getUrl();
                        }
                        C536950Kuw.LIZ(url, "fileSelectionV2", params.optString("appKey"), params.optString("authKey"));
                        return;
                    }
                    return;
                }
                if (context instanceof ContextWrapper) {
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
