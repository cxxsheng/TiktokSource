package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC529700KjF extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "statusCode", required = true)
    Number getStatusCode();

    @XBridgeParamField(isGetter = false, keyPath = "statusCode", required = true)
    void setStatusCode(Number number);
}
