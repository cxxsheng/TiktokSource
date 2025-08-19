package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.02K6, reason: invalid class name */
/* loaded from: classes.dex */
public interface C02K6 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();

    @XBridgeStringEnum(option = {"array", "bool", "double", "number", "string", "object", "int32", "long", "float"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = true)
    String getType();
}
