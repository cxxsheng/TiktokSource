package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0p1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1500080p1v extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "statusCode", required = true)
    Number getStatusCode();

    @XBridgeParamField(isGetter = false, keyPath = "statusCode", required = true)
    void setStatusCode(Number number);
}
