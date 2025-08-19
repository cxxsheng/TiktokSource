package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.1GR8, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GR8 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = false)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "errorMessage", required = false)
    String getErrorMessage();

    @XBridgeParamField(isGetter = true, keyPath = "errorType", required = false)
    String getErrorType();

    @XBridgeParamField(isGetter = false, keyPath = "containerID", required = false)
    void setContainerID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "errorMessage", required = false)
    void setErrorMessage(String str);

    @XBridgeParamField(isGetter = false, keyPath = "errorType", required = false)
    void setErrorType(String str);
}
