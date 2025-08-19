package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.12Z0, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12Z0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = false)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = false)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
    void setErrorMsg(String str);
}
