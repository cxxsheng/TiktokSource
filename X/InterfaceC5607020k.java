package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.020k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC5607020k extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = true)
    Boolean getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = true)
    void setSuccess(Boolean bool);
}
