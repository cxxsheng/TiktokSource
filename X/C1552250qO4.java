package X;

import Y.ACListenerS20S0210000_31;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552250qO4 implements IJavaMethod {
    public final IESJsBridge a;
    public final WeakReference<Context> b;

    public C1552250qO4(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.b = weakReference;
        this.a = iESJsBridge;
    }

    public final void LIZ(JsMsg jsMsg, boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("code", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.ope97", "inv1cal1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.a.invokeJsCallback(jsMsg.callback_id, jSONObject);
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        Context contextLIZIZ;
        String str;
        WeakReference<Context> weakReference = this.b;
        if (weakReference == null || weakReference.get() == null || (contextLIZIZ = C537890KwS.LIZIZ(this.b.get())) == null) {
            return;
        }
        jsMsg.needCallback = false;
        String strOptString = jsMsg.params.optString(MiPushMessage.KEY_CONTENT);
        String strOptString2 = jsMsg.params.optString(MiPushMessage.KEY_TITLE);
        String strOptString3 = jsMsg.params.optString("confirm_text");
        String strOptString4 = jsMsg.params.optString("cancel_text");
        boolean zOptBoolean = jsMsg.params.optBoolean("swap");
        DmtDialog.Builder builder = new DmtDialog.Builder(contextLIZIZ);
        builder.setTitle(strOptString2);
        builder.setMessage(strOptString);
        if (zOptBoolean) {
            str = strOptString4;
        } else {
            str = strOptString3;
        }
        builder.setPositiveButton(str, new ACListenerS20S0210000_31(this, jsMsg, zOptBoolean, 1));
        if (!zOptBoolean) {
            strOptString3 = strOptString4;
        }
        builder.setNegativeButton(strOptString3, new ACListenerS20S0210000_31(this, jsMsg, zOptBoolean, 0));
        builder.create().showDefaultDialog().setCancelable(false);
    }
}
