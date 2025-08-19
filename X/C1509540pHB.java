package X;

import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509540pHB extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getWebViewInfo";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509540pHB(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
        IBulletContainer iBulletContainer;
        View viewRealView;
        IKitViewService kitView;
        int iHashCode;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC1509550pHC interfaceC1509550pHC = (InterfaceC1509550pHC) getContextProviderFactory().provideInstance(InterfaceC1509550pHC.class);
        if (interfaceC1509550pHC != null) {
            interfaceC1509550pHC.LIZ(iReturn);
            return;
        }
        IESJsBridge iESJsBridge = (IESJsBridge) getContextProviderFactory().provideInstance(IESJsBridge.class);
        if ((iESJsBridge == null || (viewRealView = iESJsBridge.getWebView()) == null) && ((iBulletContainer = getIBulletContainer()) == null || (kitView = iBulletContainer.getKitView()) == null || (viewRealView = kitView.realView()) == null || !(viewRealView instanceof WebView))) {
            viewRealView = null;
        }
        if (viewRealView != null) {
            iHashCode = viewRealView.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1504660p9J(iHashCode, iReturn));
    }
}
