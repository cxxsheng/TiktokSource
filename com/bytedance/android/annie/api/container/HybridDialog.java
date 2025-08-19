package com.bytedance.android.annie.api.container;

import X.InterfaceC1418980mv7;
import X.InterfaceC646602Xl;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class HybridDialog extends DialogFragment implements IHybridComponent {

    /* loaded from: classes26.dex */
    public interface IDialogActionListener {

        /* renamed from: com.bytedance.android.annie.api.container.HybridDialog$IDialogActionListener$-CC, reason: invalid class name */
        /* loaded from: classes39.dex */
        public final /* synthetic */ class CC {
            public static void $default$onScroll(IDialogActionListener iDialogActionListener, int i) {
            }
        }

        void onDismiss();

        void onScroll(int i);

        void onShow();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ String getBizKey();

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    public abstract IHybridComponent getHybridComponent();

    public abstract /* synthetic */ <T extends InterfaceC646602Xl> T getService(Class<? extends T> cls);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void hide() {
    }

    public boolean isAnnieXDialog() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean isPopup() {
        return false;
    }

    public abstract void registerActionListener(IDialogActionListener iDialogActionListener);

    public abstract /* synthetic */ <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> cls, T t2);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void reloadTemplate(Map<String, ? extends Object> map);

    public void setCusCancelable(boolean z) {
    }

    public abstract void setEnableToFull(boolean z);

    public abstract void setEnableToHalf(boolean z);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void setJSBridgeListener(InterfaceC1418980mv7 interfaceC1418980mv7);

    public abstract void setOnDestroyCallback(Function0<Unit> function0);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    public void setPullDownClose(boolean z) {
    }

    public void setPullDownHeight(int i) {
    }

    @Override // X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f) {
    }

    @Override // X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    public abstract void setShowTopClose(boolean z);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void show() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void close() {
        dismissAllowingStateLoss();
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.close();
        }
        release();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String containerId() {
        String strContainerId;
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent == null || (strContainerId = hybridComponent.containerId()) == null) {
            return "";
        }
        return strContainerId;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            return hybridComponent.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.HybridType hybridType() {
        IHybridComponent.HybridType hybridType;
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent == null || (hybridType = hybridComponent.hybridType()) == null) {
            return IHybridComponent.HybridType.H5;
        }
        return hybridType;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.release();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.updateData(data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateGlobalProps(Map<String, ? extends Object> map) {
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.updateGlobalProps(map);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void load(String str, Map<String, ? extends Object> map) {
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.load(str, map);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void sendJsEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.sendJsEvent(name, data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IHybridComponent hybridComponent = getHybridComponent();
        if (hybridComponent != null) {
            hybridComponent.registerMethod(name, method);
        }
    }
}
