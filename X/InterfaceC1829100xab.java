package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829100xab extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isSuccess", required = true)
    Boolean isSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "isSuccess", required = true)
    void setSuccess(Boolean bool);
}
