package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544540qBd {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hmp] */
    public static C1221640hmp LIZ(final ContextProviderFactory contextProviderFactory, final IBridgeMethod.Access methodAccess, final IJavaMethod method, final String methodName) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodAccess, "methodAccess");
        return new AbstractC1506330pC0(contextProviderFactory, methodAccess, method, methodName) { // from class: X.0hmp
            public final String a;
            public IBridgeMethod.Access b;
            public boolean c = true;
            public final /* synthetic */ IJavaMethod d;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final IBridgeMethod.Access getAccess() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final boolean getNeedCallback() {
                return this.c;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setNeedCallback(boolean z) {
                this.c = z;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
            public final void setAccess(IBridgeMethod.Access access) {
                Intrinsics.checkNotNullParameter(access, "<set-?>");
                this.b = access;
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                KitType kitType;
                IKitViewService kitView;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("res");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JsMsg webJsMsg = getWebJsMsg(params);
                String str = webJsMsg.func;
                if (str == null || str.length() == 0) {
                    webJsMsg.func = this.a;
                }
                this.d.call(webJsMsg, jSONObjectOptJSONObject);
                this.c = webJsMsg.needCallback;
                IBulletContainer kitContainerApi = getKitContainerApi();
                if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
                    kitType = kitView.getKitType();
                } else {
                    kitType = null;
                }
                if (kitType == KitType.LYNX) {
                    iReturn.onRawSuccess(jSONObjectOptJSONObject);
                }
            }

            {
                this.d = method;
                this.a = methodName;
                this.b = methodAccess;
            }
        };
    }
}
