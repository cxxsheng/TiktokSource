package X;

import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564460qhl implements InterfaceC1641160shT {
    public final IJSBridgeManager a;

    public C1564460qhl(IJSBridgeManager originalManager) {
        Intrinsics.checkNotNullParameter(originalManager, "originalManager");
        this.a = originalManager;
    }

    @Override // X.InterfaceC1641160shT
    public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        this.a.registerMethod(name, methodProvider);
    }

    @Override // X.InterfaceC1641160shT
    public final void sendJsEvent(String str, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.sendJSEvent("rpcChannelMessage", data);
    }

    @Override // X.InterfaceC1641160shT
    public final void registerMethod(String name, BaseStatelessMethod<?, ?> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.a.registerMethod(name, method);
    }
}
