package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KA6, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KA6 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "effectId", required = true)
    String getEffectId();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "priority", required = true)
    Number getPriority();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "false", type = DefaultType.STRING), isGetter = true, keyPath = "isDefault", required = true)
    boolean isDefault();
}
