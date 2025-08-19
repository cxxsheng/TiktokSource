package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0kQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1323050kQO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "highlightLabelClickSchema", required = false)
    String getHighlightLabelClickSchema();

    @XBridgeParamField(isGetter = true, keyPath = "highlightText", required = false)
    String getHighlightText();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(intValue = 140, type = DefaultType.INT), isGetter = true, keyPath = "offsetY", required = false)
    Number getOffsetY();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = true)
    String getText();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "withArrowIcon", required = false)
    boolean getWithArrowIcon();
}
