package com.bytedance.android.live.revenue.platform.container.impl.core;

import X.C07WH;
import X.C21122917ea;
import X.InterfaceC21122617eX;
import X.InterfaceC21123417ef;
import X.InterfaceC21123517eg;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class NotifyServiceCenterStateRequestSerialImpl extends SerializableObjectBase<NotifyServiceCenterStateRequest> implements NotifyServiceCenterStateRequest, C07WH {
    public String serviceVersion;
    public int state;
    public InterfaceC21122617eX stateLoaded;
    public CachedModelProperty<InterfaceC21122617eX> stateLoadedDelegate;
    public InterfaceC21123417ef stateStarted;
    public CachedModelProperty<InterfaceC21123417ef> stateStartedDelegate;
    public InterfaceC21123517eg stateStopped;
    public CachedModelProperty<InterfaceC21123517eg> stateStoppedDelegate;

    @Override // com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest
    public InterfaceC21122617eX getStateLoaded() {
        return this.stateLoadedDelegate.getValue();
    }

    public InterfaceC21123417ef getStateStarted() {
        return this.stateStartedDelegate.getValue();
    }

    public InterfaceC21123517eg getStateStopped() {
        return this.stateStoppedDelegate.getValue();
    }

    @Override // com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest
    public void setStateLoaded(InterfaceC21122617eX value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.stateLoadedDelegate.setValue(value);
    }

    public void setStateStarted(InterfaceC21123417ef value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.stateStartedDelegate.setValue(value);
    }

    public void setStateStopped(InterfaceC21123517eg value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.stateStoppedDelegate.setValue(value);
    }

    @Override // com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest
    public String getServiceVersion() {
        FlexDataNode dataNode = getDataNode();
        NotifyServiceCenterStateRequest.LJJZZIII.getClass();
        return (String) dataNode.get(C21122917ea.LJFF, "");
    }

    @Override // com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest
    public int getState() {
        FlexDataNode dataNode = getDataNode();
        NotifyServiceCenterStateRequest.LJJZZIII.getClass();
        return ((Integer) dataNode.get(C21122917ea.LIZIZ, 0)).intValue();
    }

    public NotifyServiceCenterStateRequestSerialImpl() {
        NotifyServiceCenterStateRequest.LJJZZIII.getClass();
        this.stateStartedDelegate = new CachedModelProperty<>(getDataNode(), C21122917ea.LIZJ, null);
        this.stateLoadedDelegate = new CachedModelProperty<>(getDataNode(), C21122917ea.LIZLLL, null);
        this.stateStoppedDelegate = new CachedModelProperty<>(getDataNode(), C21122917ea.LJ, null);
    }

    public void setServiceVersion(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        NotifyServiceCenterStateRequest.LJJZZIII.getClass();
        dataNode.set(C21122917ea.LJFF, value);
    }

    @Override // com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest
    public void setState(int i) {
        FlexDataNode dataNode = getDataNode();
        NotifyServiceCenterStateRequest.LJJZZIII.getClass();
        dataNode.set(C21122917ea.LIZIZ, Integer.valueOf(i));
    }
}
