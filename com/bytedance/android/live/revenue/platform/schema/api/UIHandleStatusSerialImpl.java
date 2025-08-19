package com.bytedance.android.live.revenue.platform.schema.api;

import X.C07WH;
import X.C21125717f2;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class UIHandleStatusSerialImpl extends SerializableObjectBase<UIHandleStatus> implements UIHandleStatus, C07WH {
    public UIHandleStatus.HybridStatus hybridStatus;
    public CachedModelProperty<UIHandleStatus.HybridStatus> hybridStatusDelegate;

    @Override // com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus
    public UIHandleStatus.HybridStatus getHybridStatus() {
        return this.hybridStatusDelegate.getValue();
    }

    @Override // com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus
    public void setHybridStatus(UIHandleStatus.HybridStatus value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.hybridStatusDelegate.setValue(value);
    }

    public UIHandleStatusSerialImpl() {
        UIHandleStatus.LJLJJL.getClass();
        this.hybridStatusDelegate = new CachedModelProperty<>(getDataNode(), C21125717f2.LIZIZ, null);
    }
}
