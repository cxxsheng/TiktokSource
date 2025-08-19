package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16C3, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16C3 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = true)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorDesc", required = true)
    String getErrorDesc();

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = true)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorDesc", required = true)
    void setErrorDesc(String str);
}
