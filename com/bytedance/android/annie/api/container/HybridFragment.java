package com.bytedance.android.annie.api.container;

import X.InterfaceC1418980mv7;
import X.InterfaceC646602Xl;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class HybridFragment extends Fragment implements IHybridComponent, SceneInterface {
    public boolean isLoaded;
    public IHybridComponent mAnnieCard;
    public boolean mSupportLazyLoad = true;
    public boolean markPendingLoad;

    /* loaded from: classes14.dex */
    public interface IActionListener {
        void onBack();

        void onClose();

        void onShare(ShareInfo shareInfo);
    }

    /* loaded from: classes26.dex */
    public interface ILifeCycleListener {
        void onActivityResult(int i, int i2, Intent intent);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    public abstract void back();

    public boolean canBackPresse() {
        return true;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    public abstract void cancelLoading();

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void close();

    public void closeByReplace() {
    }

    public void closeWithFrom(boolean z) {
    }

    public abstract boolean disableDragDown();

    public void enableClose(boolean z) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ String getBizKey();

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/annie/api/container/HybridFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HybridFragment";
    }

    public abstract /* synthetic */ <T extends InterfaceC646602Xl> T getService(Class<? extends T> cls);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    public boolean isAnnieXFragment() {
        return false;
    }

    public boolean isFullScreen() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean isPopup() {
        return false;
    }

    public void realVisibleChange(boolean z) {
    }

    public void registerLifecycleListener(ILifeCycleListener lifecycleListener) {
        Intrinsics.checkNotNullParameter(lifecycleListener, "lifecycleListener");
    }

    public abstract /* synthetic */ <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> cls, T t2);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void reloadTemplate(Map<String, ? extends Object> map);

    @Deprecated(message = "没有业务调用，已废弃")
    public abstract <T> void sendJsEventWithCache(String str, T t2);

    public abstract void setCloseByGesture(boolean z);

    public abstract void setCustomMonitorKey(FragmentCustomMonitorKey fragmentCustomMonitorKey, Object obj);

    public abstract void setHybridNavBarColor(String str);

    public abstract void setHybridStatusBarBgColor(String str);

    public abstract void setHybridStatusFontMode(String str);

    public abstract void setHybridTitle(String str);

    public abstract void setHybridTitleColor(String str);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void setJSBridgeListener(InterfaceC1418980mv7 interfaceC1418980mv7);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f) {
    }

    @Override // X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    public final IHybridComponent getHybridComponent() {
        return this.mAnnieCard;
    }

    public final IHybridComponent getMAnnieCard() {
        return this.mAnnieCard;
    }

    public final boolean getMSupportLazyLoad() {
        return this.mSupportLazyLoad;
    }

    public final boolean getMarkPendingLoad() {
        return this.markPendingLoad;
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    @Deprecated(message = "不建议使用，请联系@jintai.001", replaceWith = @ReplaceWith(expression = "release()", imports = {}))
    public void handRelease() {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.release();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void hide() {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.show();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.release();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void show() {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.hide();
        }
    }

    public final boolean canBack() {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            return iHybridComponent.canGoBack();
        }
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String containerId() {
        String strContainerId;
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent == null || (strContainerId = iHybridComponent.containerId()) == null) {
            return "";
        }
        return strContainerId;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            return iHybridComponent.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.HybridType hybridType() {
        IHybridComponent.HybridType hybridType;
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent == null || (hybridType = iHybridComponent.hybridType()) == null) {
            return IHybridComponent.HybridType.H5;
        }
        return hybridType;
    }

    public final void setMAnnieCard(IHybridComponent iHybridComponent) {
        this.mAnnieCard = iHybridComponent;
    }

    public final void setMSupportLazyLoad(boolean z) {
        this.mSupportLazyLoad = z;
    }

    public final void setMarkPendingLoad(boolean z) {
        this.markPendingLoad = z;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateGlobalProps(Map<String, ? extends Object> map) {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.updateGlobalProps(map);
        }
    }

    public final IHybridComponent getHybridComponent(boolean z) {
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent == null && !this.isLoaded) {
            this.markPendingLoad = z;
        }
        return iHybridComponent;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.updateData(data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void load(String str, Map<String, ? extends Object> map) {
        this.isLoaded = true;
        this.mSupportLazyLoad = false;
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.load(str, map);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void sendJsEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.sendJsEvent(name, data);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IHybridComponent iHybridComponent = this.mAnnieCard;
        if (iHybridComponent != null) {
            iHybridComponent.registerMethod(name, method);
        }
    }
}
