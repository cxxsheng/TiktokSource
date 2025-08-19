package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KVP, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KVP extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "addCommonParams", required = true)
    boolean getAddCommonParams();

    @XBridgeParamField(isGetter = true, keyPath = "body", required = false)
    Object getBody();

    @XBridgeStringEnum(option = {"base64", "arraybuffer"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "bodyType", required = false)
    String getBodyType();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "hunterConfig", nestedClassType = C0KVU.class, required = false)
    C0KVU getHunterConfig();

    @XBridgeParamField(isGetter = true, keyPath = "method", required = true)
    String getMethod();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "usePrefetch", required = false)
    Boolean getUsePrefetch();

    @XBridgeParamField(isGetter = true, keyPath = "useUIThread", required = false)
    Boolean getUseUIThread();

    @XBridgeParamField(isGetter = true, keyPath = "isCustomizedCookie", required = false)
    Boolean isCustomizedCookie();
}
