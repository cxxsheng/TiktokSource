package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0pXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519960pXz extends AbstractC1520010pY4 {
    public final IJavaMethod b;

    public C1519960pXz(IJavaMethod iJavaMethod) {
        this.b = iJavaMethod;
    }

    @Override // X.AbstractC1520010pY4
    public final void LJIIIIZZ(Js2JavaCall js2JavaCall, C1520000pY3 c1520000pY3) {
        JsMsg jsMsg = new JsMsg();
        jsMsg.func = js2JavaCall.methodName;
        jsMsg.params = new JSONObject(js2JavaCall.params);
        jsMsg.callback_id = js2JavaCall.callbackId;
        jsMsg.type = js2JavaCall.type;
        jsMsg.version = 0;
        jsMsg.LIZ = js2JavaCall.namespace;
        jsMsg.iFrameUrl = js2JavaCall.iFrameUrl;
        jsMsg.needCallback = true;
        PermissionGroup permissionGroup = c1520000pY3.LIZIZ;
        if (permissionGroup != null) {
            jsMsg.permissionGroup = permissionGroup.toString();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.b.call(jsMsg, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.IESSupportRawMethod", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jsMsg.needCallback) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (!c1520000pY3.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Jsb async call already finished: ");
                sb.append(c1520000pY3.LIZ);
                sb.append(", stub: ");
                sb.append(c1520000pY3.hashCode());
                IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
                if (C1429440nBz.LIZ) {
                    throw illegalStateException;
                }
            }
            C1520040pY7 c1520040pY7 = (C1520040pY7) c1520000pY3.LIZJ;
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                AbstractBridge abstractBridge = c1520040pY7.LIZIZ.LJIIIIZZ;
                if (abstractBridge != null) {
                    abstractBridge.LIZLLL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, c1520040pY7.LIZ);
                }
            } else {
                c1520040pY7.getClass();
            }
            c1520000pY3.LIZLLL = false;
            if (C1429440nBz.LIZ) {
                jSONObject.optInt("code", 0);
            }
        }
    }
}
