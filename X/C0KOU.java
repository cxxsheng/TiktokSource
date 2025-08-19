package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KOU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KOU extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = false)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = false)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
    void setErrorMsg(String str);
}
