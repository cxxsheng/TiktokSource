package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522480KUh extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "addCommonParams", required = false)
    Boolean getAddCommonParams();

    @XBridgeParamField(isGetter = true, keyPath = "awemeCacheConfig", nestedClassType = InterfaceC522490KUi.class, required = false)
    InterfaceC522490KUi getAwemeCacheConfig();

    @XBridgeParamField(isGetter = true, keyPath = "body", required = false)
    Object getBody();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "bodyType", required = false)
    @XBridgeStringEnum(option = {"base64", "arraybuffer"})
    String getBodyType();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "method", required = true)
    String getMethod();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "responseCropConfig", required = false)
    Map<String, Object> getResponseCropConfig();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "usePrefetch", required = false)
    Boolean getUsePrefetch();

    @XBridgeParamField(isGetter = true, keyPath = "useUIThread", required = false)
    Boolean getUseUIThread();
}
