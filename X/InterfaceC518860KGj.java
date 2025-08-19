package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518860KGj extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientCode", required = true)
    Number getClientCode();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "httpCode", required = false)
    Number getHttpCode();

    @XBridgeParamField(isGetter = true, keyPath = "response", required = false)
    Object getResponse();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = false, keyPath = "clientCode", required = true)
    void setClientCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "header", required = false)
    void setHeader(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "httpCode", required = false)
    void setHttpCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "response", required = false)
    void setResponse(Object obj);

    @XBridgeParamField(isGetter = false, keyPath = "url", required = true)
    void setUrl(String str);
}
