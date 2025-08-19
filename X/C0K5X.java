package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K5X, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5X extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "respResource", nestedClassType = C0K5U.class, required = false)
    C0K5U getRespResource();

    @XBridgeParamField(isGetter = false, keyPath = "respResource", nestedClassType = C0K5U.class, required = false)
    void setRespResource(C0K5U c0k5u);
}
