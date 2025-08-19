package X;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429980nCr implements IHybridComponent {
    public JSBridgeManager a;

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final String containerId() {
        return "LatchMockHybridComponent";
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final View getHybridView() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void hide() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final /* synthetic */ boolean isPopup() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void reloadTemplate(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // X.InterfaceC1486820ogX
    public final /* synthetic */ void setRadius(float f) {
    }

    @Override // X.InterfaceC1486820ogX
    public final /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void show() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final IHybridComponent.HybridType hybridType() {
        return IHybridComponent.HybridType.LYNX;
    }

    public static void LIZ() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void close() {
        LIZ();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final String getBizKey() {
        JSBridgeManager jSBridgeManager = this.a;
        if (jSBridgeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeManager");
            jSBridgeManager = null;
        }
        return jSBridgeManager.LIZLLL();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void release() {
        JSBridgeManager jSBridgeManager = this.a;
        if (jSBridgeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeManager");
            jSBridgeManager = null;
        }
        jSBridgeManager.release();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateGlobalProps(Map map) {
        LIZ();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateData(Map data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void load(String str, Map map) {
        LIZ();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void sendJsEvent(String name, Object data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ();
        throw null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JSBridgeManager jSBridgeManager = this.a;
        if (jSBridgeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeManager");
            jSBridgeManager = null;
        }
        jSBridgeManager.registerMethod(name, method);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JSBridgeManager jSBridgeManager = this.a;
        if (jSBridgeManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeManager");
            jSBridgeManager = null;
        }
        jSBridgeManager.registerMethod(name, method);
    }
}
