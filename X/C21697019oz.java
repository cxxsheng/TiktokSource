package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.glue.ITTWebViewPluginInvoker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.19oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21697019oz implements ITTWebViewPluginInvoker {
    public static final Map<String, Method> LIZIZ = AbstractC21696819ox.LIZ(C21697019oz.class, "com.bytedance.webview.chromium.plugin.TTWebPluginInvoker");
    public final Object LIZ;

    public C21697019oz(Object obj) {
        this.LIZ = obj;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ITTWebViewPluginInvokerSdk112
    public final Object query(String str) {
        Method method = (Method) ((HashMap) LIZIZ).get("query");
        Object obj = this.LIZ;
        if (obj != null && method != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewPluginInvokerWrapper", "q", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.sdk112.ITTWebViewPluginInvokerSdk112
    public final boolean inform(String str, Object obj) {
        Method method = (Method) ((HashMap) LIZIZ).get("inform");
        Object obj2 = this.LIZ;
        if (obj2 != null && method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[]{str, obj})).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.glueimpl.TTWebViewPluginInvokerWrapper", "inform", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
