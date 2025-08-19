package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KL4, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KL4 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "respResource", nestedClassType = C0KL8.class, required = false)
    C0KL8 getRespResource();

    @XBridgeParamField(isGetter = false, keyPath = "respResource", nestedClassType = C0KL8.class, required = false)
    void setRespResource(C0KL8 c0kl8);
}
