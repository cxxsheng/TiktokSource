package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1500750p30 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "customIcon", required = false)
    String getCustomIcon();

    @XBridgeParamField(isGetter = true, keyPath = "duration", required = false)
    Number getDuration();

    @XBridgeStringEnum(option = {"error", "success", "warn"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "icon", required = false)
    String getIcon();

    @XBridgeParamField(isGetter = true, keyPath = "message", required = true)
    String getMessage();

    @XBridgeStringEnum(option = {"error", "success"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = false)
    String getType();
}
