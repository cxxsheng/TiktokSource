package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0xzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844610xzc extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "cInfo", nestedClassType = InterfaceC1844600xzb.class, required = false)
    InterfaceC1844600xzb getCInfo();

    @XBridgeParamField(isGetter = true, keyPath = "taskType", required = true)
    String getTaskType();

    @XBridgeParamField(isGetter = false, keyPath = "cInfo", nestedClassType = InterfaceC1844600xzb.class, required = false)
    void setCInfo(InterfaceC1844600xzb interfaceC1844600xzb);

    @XBridgeParamField(isGetter = false, keyPath = "taskType", required = true)
    void setTaskType(String str);
}
