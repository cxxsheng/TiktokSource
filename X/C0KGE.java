package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KGE, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KGE extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "category", nestedClassType = C0KGD.class, required = true)
    C0KGD getCategory();
}
