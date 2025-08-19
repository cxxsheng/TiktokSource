package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.poi.bridge.MethodType;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p9D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1504600p9D extends AbstractC1506330pC0 {
    public final String a;
    public final InterfaceC1489010ok4 b;
    public IBridgeMethod.Access c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.c = access;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Object objProvideInstance;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("kitContainerApi_key", getKitContainerApi());
        IContextProvider provider = getContextProviderFactory().getProvider(BulletContainerView.class);
        Object obj = null;
        if (provider != null) {
            objProvideInstance = provider.provideInstance();
        } else {
            objProvideInstance = null;
        }
        if (objProvideInstance instanceof View) {
            obj = objProvideInstance;
        }
        pairArr[1] = TuplesKt.to("container_webview_key", obj);
        pairArr[2] = TuplesKt.to("method_type_key", MethodType.BULLET_METHOD);
        this.b.LIZ(getContext(), params, new InterfaceC1489130okG() { // from class: X.0p9C
            @Override // X.InterfaceC1489130okG
            public final void onFailed(String str) {
                iReturn.onFailed(0, str);
            }

            @Override // X.InterfaceC1489130okG
            public final void onRawSuccess(JSONObject jSONObject) {
                iReturn.onRawSuccess(jSONObject);
            }

            @Override // X.InterfaceC1489130okG
            public final void onSuccess(Object obj2) {
                iReturn.onSuccess(obj2);
            }
        }, MapsKt__MapsKt.mutableMapOf(pairArr), getContextProviderFactory());
    }

    public /* synthetic */ C1504600p9D(String str, InterfaceC1489010ok4 interfaceC1489010ok4, ContextProviderFactory contextProviderFactory) {
        this(str, interfaceC1489010ok4, contextProviderFactory, IBridgeMethod.Access.PRIVATE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504600p9D(String jsbName, InterfaceC1489010ok4 iJsbBridgeMethodHandler, ContextProviderFactory contextProviderFactory, IBridgeMethod.Access methodAccess) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(jsbName, "jsbName");
        Intrinsics.checkNotNullParameter(iJsbBridgeMethodHandler, "iJsbBridgeMethodHandler");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(methodAccess, "methodAccess");
        this.a = jsbName;
        this.b = iJsbBridgeMethodHandler;
        this.c = methodAccess;
    }
}
