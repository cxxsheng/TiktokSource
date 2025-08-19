package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.13J9, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13J9 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "featureList", primitiveClassType = String.class, required = false)
    List<String> getFeatureList();

    @XBridgeParamField(isGetter = true, keyPath = "featureName", required = false)
    String getFeatureName();

    @XBridgeParamField(isGetter = true, keyPath = "group", required = true)
    String getGroup();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();
}
