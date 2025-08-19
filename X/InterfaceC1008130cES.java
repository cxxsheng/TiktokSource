package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0cES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1008130cES extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "action_code", required = false)
    Number getActionCode();

    @XBridgeParamField(isGetter = false, keyPath = "action_code", required = false)
    void setActionCode(Number number);
}
