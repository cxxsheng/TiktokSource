package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.1GRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336541GRl extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "adAgainFinishedTimes", required = true)
    Number getAdAgainFinishedTimes();

    @XBridgeParamField(isGetter = true, keyPath = "businessCode", required = true)
    Number getBusinessCode();

    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = true)
    String getErrorMsg();

    @XBridgeParamField(isGetter = true, keyPath = "subCode", required = true)
    Number getSubCode();

    @XBridgeParamField(isGetter = false, keyPath = "adAgainFinishedTimes", required = true)
    void setAdAgainFinishedTimes(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "businessCode", required = true)
    void setBusinessCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = true)
    void setErrorMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "subCode", required = true)
    void setSubCode(Number number);
}
