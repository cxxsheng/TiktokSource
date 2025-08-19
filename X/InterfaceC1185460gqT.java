package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0gqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185460gqT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = true)
    Boolean getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = true)
    void setSuccess(Boolean bool);
}
