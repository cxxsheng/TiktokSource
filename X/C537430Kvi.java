package X;

import android.content.Context;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537430Kvi implements IJavaMethod {
    public final C537480Kvn a;
    public final IESJsBridge b;
    public String c;
    public final WeakReference<Context> d;

    public C537430Kvi(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.b = iESJsBridge;
        this.d = weakReference;
        C537480Kvn c537480Kvn = new C537480Kvn(this, weakReference);
        this.a = c537480Kvn;
        c537480Kvn.e = false;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        jsMsg.needCallback = false;
        this.c = jsMsg.callback_id;
        this.a.LIZLLL(jsMsg.params);
        C536950Kuw.LIZ(this.b.getWebView().getUrl(), "fileSelection", jsMsg.params.optString("appKey"), jsMsg.params.optString("authKey"));
    }
}
