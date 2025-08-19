package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Vbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC805390Vbq extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = false)
    String getTraceId();

    @XBridgeParamField(isGetter = false, keyPath = "traceId", required = false)
    void setTraceId(String str);
}
