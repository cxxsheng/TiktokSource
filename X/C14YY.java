package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.14YY, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14YY extends XBaseParamModel {
    @XBridgeStringEnum(option = {"start", "end"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "fpsTimeSlot", required = true)
    String getFpsTimeSlot();

    @XBridgeParamField(isGetter = true, keyPath = "fpsType", required = true)
    String getFpsType();
}
