package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1219470hjK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeIdForPreCache", required = false)
    String getAwemeIdForPreCache();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "containerId", required = true)
    String getContainerId();

    @XBridgeParamField(isGetter = true, keyPath = "ids", primitiveClassType = String.class, required = true)
    List<String> getIds();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();
}
