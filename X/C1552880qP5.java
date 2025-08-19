package X;

import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552880qP5 implements IJavaMethod {
    public final DMTJsBridge a;
    public final IESJsBridge b;

    public C1552880qP5(DMTJsBridge dMTJsBridge, IESJsBridge iESJsBridge) {
        this.a = dMTJsBridge;
        this.b = iESJsBridge;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        if (jsMsg == null) {
            return;
        }
        jsMsg.needCallback = false;
        Object obj = this.a;
        if (obj == null) {
            obj = this.b;
        }
        String func = jsMsg.func;
        Intrinsics.checkNotNullExpressionValue(func, "func");
        C1552100qNp c1552100qNp = new C1552100qNp(func, jsMsg.params, jsMsg.callback_id, obj, jSONObject);
        EventBusWrapper.post(c1552100qNp);
        C1553120qPT.LIZ(c1552100qNp);
    }
}
