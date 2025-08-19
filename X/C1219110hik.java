package X;

import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219110hik extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "taskDownloadInfo";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1219110hik(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        View viewRealView;
        IKitViewService kitView;
        int iHashCode;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IESJsBridge iESJsBridge = (IESJsBridge) getContextProviderFactory().provideInstance(IESJsBridge.class);
        if (iESJsBridge == null || (viewRealView = iESJsBridge.getWebView()) == null) {
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi == null || (kitView = kitContainerApi.getKitView()) == null || (viewRealView = kitView.realView()) == null || !(viewRealView instanceof WebView)) {
                viewRealView = null;
            }
            if (!(viewRealView instanceof WebView)) {
                viewRealView = null;
            }
        }
        if (viewRealView != null) {
            iHashCode = viewRealView.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1219120hil(iHashCode, iReturn));
    }
}
