package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K5Y, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5Y extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "statusCode", required = true)
    Number getStatusCode();

    @XBridgeParamField(isGetter = false, keyPath = "statusCode", required = true)
    void setStatusCode(Number number);
}
