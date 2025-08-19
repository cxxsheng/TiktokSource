package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Kxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC538670Kxi extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "err_code", required = true)
    Number getErrCode();

    @XBridgeParamField(isGetter = true, keyPath = "err_message", required = true)
    String getErrMessage();

    @XBridgeParamField(isGetter = false, keyPath = "err_code", required = true)
    void setErrCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "err_message", required = true)
    void setErrMessage(String str);
}
