package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0hJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1203420hJR extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "actionType", required = true)
    Number getActionType();

    @XBridgeParamField(isGetter = true, keyPath = "createInfo", nestedClassType = InterfaceC1203280hJD.class, required = false)
    InterfaceC1203280hJD getCreateInfo();

    @XBridgeParamField(isGetter = true, keyPath = "sendQuery", required = false)
    String getSendQuery();
}
