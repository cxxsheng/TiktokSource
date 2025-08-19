package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522440KUd extends XBaseParamModel {
    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = true, type = DefaultType.BOOL), isGetter = true, keyPath = "addCommonParams", required = true)
    boolean getAddCommonParams();

    @XBridgeParamField(isGetter = true, keyPath = "body", required = false)
    Object getBody();

    @XBridgeStringEnum(option = {"arraybuffer", "base64"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "bodyType", required = false)
    String getBodyType();

    @XBridgeParamField(isGetter = true, keyPath = "extraInfo", required = false)
    Map<String, Object> getExtraInfo();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "maxLength", required = false)
    Number getMaxLength();

    @XBridgeParamField(isGetter = true, keyPath = "method", required = true)
    String getMethod();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "streamLoadType", required = false)
    Number getStreamLoadType();

    @XBridgeParamField(isGetter = true, keyPath = "streamSessionId", required = false)
    String getStreamSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "usePrefetch", required = false)
    Boolean getUsePrefetch();

    @XBridgeParamField(isGetter = true, keyPath = "useUIThread", required = false)
    Boolean getUseUIThread();

    @XBridgeParamField(isGetter = true, keyPath = "isCustomizedCookie", required = false)
    Boolean isCustomizedCookie();
}
