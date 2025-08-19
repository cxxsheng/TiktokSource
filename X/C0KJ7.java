package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KJ7, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KJ7 extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "envType", required = true)
    @XBridgeIntEnum(option = {0, 1, 2, 3})
    Number getEnvType();

    @XBridgeParamField(isGetter = true, keyPath = "swimlane", required = true)
    String getSwimlane();
}
