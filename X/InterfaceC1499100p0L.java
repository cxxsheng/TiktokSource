package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499100p0L extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "backgroundColor", required = false)
    String getBackgroundColor();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "style", required = false)
    @XBridgeStringEnum(option = {"dark", "light"})
    String getStyle();

    @XBridgeParamField(isGetter = true, keyPath = "visible", required = false)
    Boolean getVisible();
}
