package X;

import android.webkit.JavascriptInterface;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J5Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J5Q {
    public BdpAppContext LIZ;
    public C0J5R LIZIZ;
    public IApiRuntime LIZJ;
    public final String LIZLLL;

    public C0J5Q(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webId:");
        sb.append(i);
        this.LIZLLL = StringBuilderCache.release(sb);
    }

    @JavascriptInterface
    public final String invoke(String str, String str2, int i) {
        BdpAppContext bdpAppContext = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#doInvoke event=");
        sb.append(str);
        sb.append(" cbId=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (bdpAppContext == null) {
            BdpLogger.i("InteractDebugWebBridge", this.LIZLLL, strRelease);
        } else {
            bdpAppContext.getLog().i("InteractDebugWebBridge", strRelease, this.LIZLLL);
        }
        ApiCallbackData.Builder.Companion companion = ApiCallbackData.Builder.Companion;
        if (str == null) {
            str = "";
        }
        return companion.createFail(str, "api is not exist", 0).build().toString();
    }

    @JavascriptInterface
    public final void publish(final String str, final String str2, String str3) {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("InteractDebugWebBridge", "#publish event", str, "param", str2);
        }
        BdpAppContext bdpAppContext = this.LIZ;
        if (bdpAppContext != null && this.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WebBridge publish event:");
            sb.append(str);
            BdpPool.directRun(StringBuilderCache.release(sb), new Callable() { // from class: X.0J5P
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    BdpAppContext bdpAppContext2 = this.a.LIZ;
                    Intrinsics.checkNotNull(bdpAppContext2);
                    JsRuntimeService jsRuntimeService = (JsRuntimeService) bdpAppContext2.getService(JsRuntimeService.class);
                    String str4 = str;
                    Intrinsics.checkNotNull(str4);
                    String str5 = str2;
                    C0J5R c0j5r = this.a.LIZIZ;
                    Intrinsics.checkNotNull(c0j5r);
                    jsRuntimeService.sendMsgToJsCore(str4, str5, c0j5r.LIZIZ);
                    return null;
                }
            });
            return;
        }
        if (bdpAppContext == null) {
            BdpLogger.e("InteractDebugWebBridge", this.LIZLLL, "#publish (return: appContext has not bind)");
        } else {
            bdpAppContext.getLog().e("InteractDebugWebBridge", "#publish (return: appContext has not bind)", this.LIZLLL);
        }
    }
}
