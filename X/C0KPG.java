package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KPG, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KPG extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientCode", required = true)
    Number getClientCode();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = true)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "httpCode", required = true)
    Number getHttpCode();

    @XBridgeParamField(isGetter = true, keyPath = "prefetchStatus", required = false)
    Number getPrefetchStatus();

    @XBridgeParamField(isGetter = true, keyPath = "rawResponse", required = true)
    String getRawResponse();

    @XBridgeParamField(isGetter = true, keyPath = "response", required = true)
    Map<String, Object> getResponse();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "responseType", required = true)
    @XBridgeStringEnum(option = {"base64", "arraybuffer"})
    String getResponseType();

    @XBridgeParamField(isGetter = false, keyPath = "clientCode", required = true)
    void setClientCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "header", required = true)
    void setHeader(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "httpCode", required = true)
    void setHttpCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "prefetchStatus", required = false)
    void setPrefetchStatus(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "rawResponse", required = true)
    void setRawResponse(String str);

    @XBridgeParamField(isGetter = false, keyPath = "response", required = true)
    void setResponse(Map<String, ? extends Object> map);

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "responseType", required = true)
    @XBridgeStringEnum(option = {"base64", "arraybuffer"})
    void setResponseType(String str);
}
