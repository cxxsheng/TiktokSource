package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KRE, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KRE extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "response", required = true)
    Map<String, Object> getResponse();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = true)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = false, keyPath = "response", required = true)
    void setResponse(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "uri", required = true)
    void setUri(String str);

    @XBridgeParamField(isGetter = false, keyPath = "url", required = true)
    void setUrl(String str);
}
