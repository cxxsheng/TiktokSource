package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KLT, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KLT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "requestId", required = true)
    String getRequestId();

    @XBridgeParamField(isGetter = false, keyPath = "requestId", required = true)
    void setRequestId(String str);
}
