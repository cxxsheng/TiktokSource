package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.14XU, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "forceLocate", required = true)
    Number getForceLocate();

    @XBridgeParamField(isGetter = true, keyPath = "silent", required = true)
    Number getSilent();

    @XBridgeParamField(isGetter = true, keyPath = "isLegitimate", required = true)
    Number isLegitimate();
}
