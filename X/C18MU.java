package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18MU, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18MU extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "error_code", required = true)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "error_msg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = false, keyPath = "error_code", required = true)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "error_msg", required = false)
    void setErrorMsg(String str);
}
