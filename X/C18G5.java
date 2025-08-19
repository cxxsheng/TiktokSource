package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18G5, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18G5 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "serviceSubscribeInfo", nestedClassType = C18G7.class, required = false)
    C18G7 getServiceSubscribeInfo();

    @XBridgeParamField(isGetter = false, keyPath = "serviceSubscribeInfo", nestedClassType = C18G7.class, required = false)
    void setServiceSubscribeInfo(C18G7 c18g7);
}
