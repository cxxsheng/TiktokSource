package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0Vg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC808000Vg3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_id_list", primitiveClassType = String.class, required = false)
    List<String> getAwemeIdList();

    @XBridgeParamField(isGetter = true, keyPath = "awemeList", nestedClassType = InterfaceC808010Vg4.class, required = false)
    List<InterfaceC808010Vg4> getAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "container_id", required = true)
    String getContainerId();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "dataType", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getDataType();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "operation_type", required = true)
    Number getOperationType();
}
