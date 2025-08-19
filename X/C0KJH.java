package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KJH, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KJH extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "creationId", required = true)
    String getCreationId();

    @XBridgeParamField(isGetter = false, keyPath = "creationId", required = true)
    void setCreationId(String str);
}
