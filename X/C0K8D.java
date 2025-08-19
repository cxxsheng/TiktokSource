package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K8D, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K8D extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = false)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "params", nestedClassType = C0K8C.class, required = false)
    C0K8C getParams();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();
}
