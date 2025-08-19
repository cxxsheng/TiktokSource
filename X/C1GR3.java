package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.1GR3, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GR3 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isSuccess", required = false)
    Boolean isSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "isSuccess", required = false)
    void setSuccess(Boolean bool);
}
