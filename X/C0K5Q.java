package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0K5Q, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5Q extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientCode", required = true)
    Number getClientCode();

    @XBridgeParamField(isGetter = true, keyPath = "filePath", required = true)
    String getFilePath();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "httpCode", required = false)
    Number getHttpCode();

    @XBridgeParamField(isGetter = true, keyPath = "response", required = false)
    Map<String, Object> getResponse();

    @XBridgeParamField(isGetter = false, keyPath = "clientCode", required = true)
    void setClientCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "filePath", required = true)
    void setFilePath(String str);

    @XBridgeParamField(isGetter = false, keyPath = "header", required = false)
    void setHeader(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "httpCode", required = false)
    void setHttpCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "response", required = false)
    void setResponse(Map<String, ? extends Object> map);
}
