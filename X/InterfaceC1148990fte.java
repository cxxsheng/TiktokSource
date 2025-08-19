package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1148990fte extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "error_code", required = true)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "error_msg", required = true)
    String getErrorMsg();

    @XBridgeParamField(isGetter = false, keyPath = "error_code", required = true)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "error_msg", required = true)
    void setErrorMsg(String str);
}
