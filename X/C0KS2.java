package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KS2, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KS2 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientCode", required = true)
    Number getClientCode();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "httpCode", required = false)
    Number getHttpCode();

    @XBridgeParamField(isGetter = true, keyPath = "response", required = false)
    Map<String, Object> getResponse();

    @XBridgeParamField(isGetter = true, keyPath = "tempFiles", nestedClassType = C0KS3.class, required = true)
    List<C0KS3> getTempFiles();

    @XBridgeParamField(isGetter = false, keyPath = "clientCode", required = true)
    void setClientCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "header", required = false)
    void setHeader(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "httpCode", required = false)
    void setHttpCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "response", required = false)
    void setResponse(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "tempFiles", nestedClassType = C0KS3.class, required = true)
    void setTempFiles(List<? extends C0KS3> list);
}
