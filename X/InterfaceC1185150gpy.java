package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0gpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185150gpy extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);
}
