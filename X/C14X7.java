package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.14X7, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14X7 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", nestedClassType = C14XI.class, required = true)
    C14XI getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    String getData();

    @XBridgeStringEnum(option = {"only_data"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = true)
    String getType();
}
