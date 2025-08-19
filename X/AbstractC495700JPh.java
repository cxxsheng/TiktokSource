package X;

import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.io.IOException;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC495700JPh extends BaseNativeComponent<InterfaceC495850JPw, C1CCA, FrameLayout> {
    public final C484670Iso a;

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final /* bridge */ /* synthetic */ FrameLayout getPage() {
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final BdpAppContext getBdpAppContext() {
        return this.a;
    }

    public AbstractC495700JPh(C484670Iso miniAppContext) {
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.a = miniAppContext;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void attach(InterfaceC495850JPw interfaceC495850JPw) {
        InterfaceC495850JPw hostWebView = interfaceC495850JPw;
        Intrinsics.checkNotNullParameter(hostWebView, "hostWebView");
        if (getWebViewRuntime() == null) {
            setWebViewRuntime(hostWebView);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already attached to webView with id: ");
        InterfaceC495850JPw webViewRuntime = getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        sb.append(webViewRuntime.getWebViewId());
        sb.append(", can't reattach to webView with id: ");
        sb.append(hostWebView.getWebViewId());
        C0JTV.LIZJ("BaseNativeComponent", StringBuilderCache.release(sb));
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void publishEventToJsc(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((JsRuntimeService) this.a.getService(JsRuntimeService.class)).sendMsgToJsCore(event, args, getWebViewId());
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void publishEventToWebView(String event, String args) throws IOException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((WebViewManager) this.a.getService(WebViewManager.class)).publish(getWebViewId(), event, args);
    }

    public final void LIZ(JSONObject data, C495740JPl callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((JsRuntimeService) this.a.getService(JsRuntimeService.class)).sendJsonDataToJsCore("onCameraFrame", data, new ALambdaS842S0100000_11((InterfaceC495770JPo) callback, 375));
    }
}
