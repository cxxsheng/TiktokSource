package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0gw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1188970gw8 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "maxDepth", required = true)
    Number getMaxDepth();

    @XBridgeParamField(isGetter = false, keyPath = "maxDepth", required = true)
    void setMaxDepth(Number number);
}
