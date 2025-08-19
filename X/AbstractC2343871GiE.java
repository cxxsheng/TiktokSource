package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2343871GiE implements IECExternalButton, IExternalButton {
    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public View getButtonViewInMore() {
        return null;
    }

    public abstract Context getContext();

    public abstract View getRealView();

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    @Deprecated(message = "使用 onViewWillDetach 替代", replaceWith = @ReplaceWith(expression = "onViewWillDetach()", imports = {}))
    public void onHide() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onLoad() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    @Deprecated(message = "使用 onViewAttached 替代", replaceWith = @ReplaceWith(expression = "onViewAttached()", imports = {}))
    public void onShow() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public boolean onTriggerAnimation(long j) {
        return false;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onUnload() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewDetached() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton, X.InterfaceC1447650nfM
    public void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewWillDetach() {
    }

    public abstract void setRealView(View view);

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public void onShow(ToolbarMatchInterface toolbarMatchInterface) {
        IExternalButton.DefaultImpls.onShow(this, toolbarMatchInterface);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton
    public void onBehaviorUpdate(String extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
    }
}
