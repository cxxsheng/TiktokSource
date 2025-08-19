package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Vbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC805260Vbd extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Object getData();

    @XBridgeParamField(isGetter = true, keyPath = "logId", required = true)
    String getLogId();

    @XBridgeParamField(isGetter = true, keyPath = "message", required = true)
    String getMessage();

    @XBridgeParamField(isGetter = false, keyPath = "data", required = true)
    void setData(Object obj);

    @XBridgeParamField(isGetter = false, keyPath = "logId", required = true)
    void setLogId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "message", required = true)
    void setMessage(String str);
}
