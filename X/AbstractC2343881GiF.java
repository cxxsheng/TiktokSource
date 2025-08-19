package X;

import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2343881GiF implements IECExternalButton, IExternalButton {
    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public final String getTargetButtonName() {
        return "COMMERCE";
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onHide() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onLoad() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onShow() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final boolean onTriggerAnimation(long j) {
        return false;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onUnload() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewDetached() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final void onViewWillDetach() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public final View getView() {
        throw new IllegalStateException("should not call getView");
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
        IExternalButton.DefaultImpls.onShow(this, toolbarMatchInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public final void onBehaviorUpdate(String extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
    }
}
