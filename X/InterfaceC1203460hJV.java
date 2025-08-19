package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0hJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1203460hJV extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "agentAction", nestedClassType = InterfaceC1203420hJR.class, required = true)
    InterfaceC1203420hJR getAgentAction();

    @XBridgeParamField(isGetter = true, keyPath = "agentMethod", required = true)
    String getAgentMethod();
}
