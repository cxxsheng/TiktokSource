package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1219490hjM extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);
}
