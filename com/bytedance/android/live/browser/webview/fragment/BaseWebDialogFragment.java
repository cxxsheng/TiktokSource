package com.bytedance.android.live.browser.webview.fragment;

import X.C1486500og1;
import X.InterfaceC945780abt;
import com.bytedance.android.live.browser.ICustomWebViewMonitor;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.livesdk.LiveDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public abstract class BaseWebDialogFragment extends LiveDialogFragment {
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/webview/fragment/BaseWebDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseWebDialogFragment";
    }

    public abstract <T> void sendJsEvent(String str, T t2);

    public abstract void setCusCancelable(boolean z);

    public abstract void setCustomWebViewMonitor(ICustomWebViewMonitor iCustomWebViewMonitor);

    public abstract void setEnableToFull(boolean z);

    public abstract void setEnableToHalf(boolean z);

    public abstract void setJsBridgeCallback(Function1<? super InterfaceC945780abt, Unit> function1);

    public abstract void setLynxCallback(C1486500og1 c1486500og1);

    public abstract void setOnDestroyCallback(Function0<Unit> function0);

    public abstract void setProp(String str, int i, int i2, int i3, int i4, BaseHybridParamVo.HybridType hybridType);

    public abstract void setShowTopClose(boolean z);
}
