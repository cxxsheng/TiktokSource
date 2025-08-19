package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Va4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804290Va4 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "logId", required = false)
    String getLogId();

    @XBridgeParamField(isGetter = true, keyPath = "response", required = false)
    String getResponse();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = false)
    Number getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "logId", required = false)
    void setLogId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "response", required = false)
    void setResponse(String str);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = false)
    void setStatus(Number number);
}
