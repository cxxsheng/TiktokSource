package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522650KUy extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "format", required = false)
    String getFormat();

    @XBridgeParamField(isGetter = true, keyPath = "quality", required = false)
    Number getQuality();

    @XBridgeParamField(isGetter = true, keyPath = "scalingRatio", required = true)
    Number getScalingRatio();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = true)
    String getUri();
}
