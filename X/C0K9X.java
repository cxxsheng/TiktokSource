package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K9X, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K9X extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "task_id", required = true)
    String getTaskId();

    @XBridgeParamField(isGetter = true, keyPath = "is_received", required = true)
    boolean isReceived();
}
