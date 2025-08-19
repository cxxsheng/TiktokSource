package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0pUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1517890pUe extends XBaseResultModel {
    @XBridgeStringEnum(option = {"denied", "permitted", "restricted", "undetermined"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "status", required = true)
    String getStatus();

    @XBridgeStringEnum(option = {"denied", "permitted", "restricted", "undetermined"})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "status", required = true)
    void setStatus(String str);
}
