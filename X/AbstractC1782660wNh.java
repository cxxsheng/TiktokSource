package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1782660wNh extends BaseNativeComponent<C0IY4, ViewGroup, AppbrandSinglePage> {
    public final MiniAppContext a;
    public InterfaceC1782670wNi b;

    public abstract View LIZ(Context context, ParamsProvider paramsProvider, WebEventCallback webEventCallback);

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final BdpAppContext getBdpAppContext() {
        return this.a;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final AppbrandSinglePage getPage() {
        C0IY4 webViewRuntime = getWebViewRuntime();
        if (webViewRuntime != null) {
            return webViewRuntime.getPage();
        }
        return null;
    }

    public AbstractC1782660wNh(MiniAppContext miniAppContext) {
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.a = miniAppContext;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void publishEventToJsc(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        InterfaceC1782670wNi interfaceC1782670wNi = this.b;
        if (interfaceC1782670wNi != null) {
            interfaceC1782670wNi.publishEventToJsc(event, args);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void publishEventToWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        InterfaceC1782670wNi interfaceC1782670wNi = this.b;
        if (interfaceC1782670wNi != null) {
            interfaceC1782670wNi.publishEventToWebView(event, args);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final View onCreateView(Context context, ViewGroup container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        return LIZ(context, properties, webEventCallback);
    }
}
