package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0LJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC545100LJh extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = false)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = true, keyPath = "response", required = false)
    String getResponse();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = false)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
    void setErrorMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "response", required = false)
    void setResponse(String str);
}
