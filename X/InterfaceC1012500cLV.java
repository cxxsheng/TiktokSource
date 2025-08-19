package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0cLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1012500cLV extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Boolean getResult();

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
    void setErrorMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Boolean bool);
}
