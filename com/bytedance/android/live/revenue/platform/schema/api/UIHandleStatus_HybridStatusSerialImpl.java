package com.bytedance.android.live.revenue.platform.schema.api;

import X.C07WH;
import X.C21125817f3;
import X.InterfaceC21126017f5;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class UIHandleStatus_HybridStatusSerialImpl extends SerializableObjectBase<UIHandleStatus.HybridStatus> implements UIHandleStatus.HybridStatus, C07WH {
    public InterfaceC21126017f5 failedInfo;
    public CachedModelProperty<InterfaceC21126017f5> failedInfoDelegate;
    public int type;

    public InterfaceC21126017f5 getFailedInfo() {
        return this.failedInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus.HybridStatus
    public void setFailedInfo(InterfaceC21126017f5 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.failedInfoDelegate.setValue(value);
    }

    public UIHandleStatus_HybridStatusSerialImpl() {
        UIHandleStatus.HybridStatus.LJLJJI.getClass();
        this.failedInfoDelegate = new CachedModelProperty<>(getDataNode(), C21125817f3.LIZJ, null);
    }

    @Override // com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus.HybridStatus
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        UIHandleStatus.HybridStatus.LJLJJI.getClass();
        return ((Integer) dataNode.get(C21125817f3.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus.HybridStatus
    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        UIHandleStatus.HybridStatus.LJLJJI.getClass();
        dataNode.set(C21125817f3.LIZIZ, Integer.valueOf(i));
    }
}
