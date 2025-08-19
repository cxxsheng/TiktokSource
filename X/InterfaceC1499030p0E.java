package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p0E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499030p0E extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "backgroundColor", required = false)
    String getBackgroundColor();

    @XBridgeStringEnum(option = {"dark", "light"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "style", required = false)
    String getStyle();

    @XBridgeParamField(isGetter = true, keyPath = "visible", required = false)
    Boolean getVisible();
}
