package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0f7B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1118940f7B extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = false)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "installSuccess", required = false)
    Number getInstallSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = false)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "installSuccess", required = false)
    void setInstallSuccess(Number number);
}
