package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fCK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122130fCK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessId", required = true)
    String getBusinessId();

    @XBridgeParamField(isGetter = true, keyPath = "componentId", required = true)
    String getComponentId();
}
