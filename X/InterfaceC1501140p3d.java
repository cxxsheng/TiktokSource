package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0p3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1501140p3d extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "requestId", required = true)
    String getRequestId();

    @XBridgeParamField(isGetter = false, keyPath = "requestId", required = true)
    void setRequestId(String str);
}
