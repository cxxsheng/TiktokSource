package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K8H, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K8H extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clearCacheType", required = true)
    Number getClearCacheType();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
