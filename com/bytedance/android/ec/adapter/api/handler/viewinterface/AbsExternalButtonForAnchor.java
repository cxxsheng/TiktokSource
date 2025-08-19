package com.bytedance.android.ec.adapter.api.handler.viewinterface;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class AbsExternalButtonForAnchor implements IECExternalButton {
    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public View getButtonViewInMore() {
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
    public String getTargetButtonName() {
        return "COMMERCE";
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onHide() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onLoad() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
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
    public void onViewAttached(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewDetached() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewWillAttach(ECRect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public void onViewWillDetach() {
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
    public View getView() {
        throw new IllegalStateException("should not call getView");
    }
}
