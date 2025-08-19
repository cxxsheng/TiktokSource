package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20348014ct extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Number getResult();

    @XBridgeParamField(isGetter = true, keyPath = "resultMsg", required = true)
    String getResultMsg();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = true)
    void setResult(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "resultMsg", required = true)
    void setResultMsg(String str);
}
