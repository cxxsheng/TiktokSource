package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0f7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119070f7O extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "canShow", required = true)
    Number getCanShow();

    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = false)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMessage", required = false)
    String getErrorMessage();

    @XBridgeParamField(isGetter = true, keyPath = "outputParams", required = false)
    Map<String, Object> getOutputParams();

    @XBridgeParamField(isGetter = false, keyPath = "canShow", required = true)
    void setCanShow(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = false)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMessage", required = false)
    void setErrorMessage(String str);

    @XBridgeParamField(isGetter = false, keyPath = "outputParams", required = false)
    void setOutputParams(Map<String, ? extends Object> map);
}
