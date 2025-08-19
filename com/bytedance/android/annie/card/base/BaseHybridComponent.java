package com.bytedance.android.annie.card.base;

import X.C1422160n0F;
import X.C1538300q1Z;
import X.C1538380q1h;
import X.C1538480q1r;
import X.InterfaceC1418980mv7;
import X.InterfaceC1422200n0J;
import X.InterfaceC1430870nEI;
import X.InterfaceC1538090q1E;
import X.InterfaceC406220FpZ;
import X.InterfaceC646602Xl;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.service.data.DataProviderService;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public abstract class BaseHybridComponent implements IHybridComponent, InterfaceC1430870nEI {
    public static final C1538480q1r Companion = new Object() { // from class: X.0q1r
    };
    public final C1538380q1h annieContext;
    public AnnieXLiveContext annieXLiveContext;
    public InterfaceC406220FpZ dataHolder;
    public DataProviderService dataProviderService;
    public String mContainerId;

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    public abstract JSBridgeManager getJSBridgeManger();

    public abstract View getView();

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void hide() {
    }

    public boolean isAnnieXComponent() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* synthetic */ boolean isPopup() {
        return false;
    }

    public abstract void onPause();

    public abstract void onResume();

    public abstract void registerLifecycleCallback(InterfaceC1538090q1E interfaceC1538090q1E);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // X.InterfaceC1486820ogX
    public /* synthetic */ void setRadius(float f) {
    }

    @Override // X.InterfaceC1486820ogX
    public /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void show() {
    }

    public void updateHybridParamsNew(CardParamVoNew params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public abstract void updateScreenMetrics(int i, int i2);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String containerId() {
        return this.mContainerId;
    }

    public BaseHybridComponent() {
        this((C1538380q1h) null);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        return getView();
    }

    public C1538300q1Z getAnnieContext() {
        C1538380q1h c1538380q1h = this.annieContext;
        if (c1538380q1h == null) {
            AnnieXLiveContext annieXLiveContext = this.annieXLiveContext;
            Intrinsics.checkNotNull(annieXLiveContext);
            return annieXLiveContext;
        }
        return c1538380q1h;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        InterfaceC406220FpZ interfaceC406220FpZ = this.dataHolder;
        if (interfaceC406220FpZ != null) {
            interfaceC406220FpZ.release();
        }
        this.dataProviderService.LIZ();
        Lazy lazy = ComponentManager.LIZ;
        String containerId = this.mContainerId;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        ((HashMap) ComponentManager.LIZ.getValue()).remove(containerId);
        HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map = SocketManager.LIZ;
        SocketManager socketManagerLIZ = C1422160n0F.LIZ();
        String str = this.mContainerId;
        socketManagerLIZ.getClass();
        SocketManager.LIZ(str, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseHybridComponent(AnnieXLiveContext annieXLiveContext) {
        this((C1538380q1h) null);
        Intrinsics.checkNotNullParameter(annieXLiveContext, "annieXLiveContext");
        this.annieXLiveContext = annieXLiveContext;
    }

    public <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    public BaseHybridComponent(C1538380q1h c1538380q1h) {
        String uuid;
        String bizKey;
        this.annieContext = c1538380q1h;
        if (c1538380q1h != null) {
            uuid = c1538380q1h.getUuid();
        } else {
            AnnieXLiveContext annieXLiveContext = this.annieXLiveContext;
            if (annieXLiveContext == null || (uuid = annieXLiveContext.getUuid()) == null) {
                uuid = "";
            }
        }
        this.mContainerId = uuid;
        if (c1538380q1h != null) {
            bizKey = c1538380q1h.getBizKey();
        } else {
            AnnieXLiveContext annieXLiveContext2 = this.annieXLiveContext;
            if (annieXLiveContext2 == null || (bizKey = annieXLiveContext2.getBizKey()) == null) {
                bizKey = "host";
            }
        }
        this.dataProviderService = new DataProviderService(bizKey);
        Lazy lazy = ComponentManager.LIZ;
        String containerId = this.mContainerId;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Lazy lazy2 = ComponentManager.LIZ;
        if (!((HashMap) lazy2.getValue()).containsKey(containerId)) {
            ((HashMap) lazy2.getValue()).put(containerId, new WeakReference(this));
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            jSBridgeManger.registerMethod(name, method);
        }
    }

    public <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void sendJsEvent(String name, T data) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        JSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            jSBridgeManger.sendJSEvent(name, data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JSBridgeManager jSBridgeManger = getJSBridgeManger();
        if (jSBridgeManger != null) {
            jSBridgeManger.registerMethod(name, method);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0154 A[Catch: all -> 0x0182, TryCatch #2 {all -> 0x0182, blocks: (B:77:0x010e, B:81:0x0117, B:85:0x011e, B:90:0x013c, B:93:0x0143, B:95:0x0147, B:112:0x017e, B:89:0x0132, B:102:0x0154, B:107:0x0172, B:111:0x017c, B:106:0x0168, B:87:0x0128, B:104:0x015e), top: B:124:0x010e, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d A[Catch: all -> 0x00bb, TryCatch #5 {all -> 0x00bb, blocks: (B:20:0x0047, B:24:0x0050, B:28:0x0057, B:33:0x0075, B:36:0x007c, B:38:0x0080, B:55:0x00b7, B:32:0x006b, B:45:0x008d, B:50:0x00ab, B:54:0x00b5, B:49:0x00a1, B:47:0x0097, B:30:0x0061), top: B:130:0x0047, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> observeWith(java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.base.BaseHybridComponent.observeWith(java.lang.String, java.lang.String):java.util.Map");
    }
}
