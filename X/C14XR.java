package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14XR, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XR extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = C14XS.class, required = true)
    C14XS getData();

    @XBridgeParamField(isGetter = true, keyPath = "permission", required = true)
    String getPermission();

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = C14XS.class, required = true)
    void setData(C14XS c14xs);

    @XBridgeParamField(isGetter = false, keyPath = "permission", required = true)
    void setPermission(String str);
}
