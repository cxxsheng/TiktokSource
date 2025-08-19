package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC537640Kw3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cropRatioHeight", required = false)
    Number getCropRatioHeight();

    @XBridgeParamField(isGetter = true, keyPath = "cropRatioWidth", required = false)
    Number getCropRatioWidth();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "feature", required = true)
    @XBridgeIntEnum(option = {0, 1, 2})
    Number getFeature();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(intValue = 0, type = DefaultType.INT), isGetter = true, keyPath = "maxFileSize", required = false)
    Number getMaxFileSize();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(intValue = 1, type = DefaultType.INT), isGetter = true, keyPath = "maxSelectNum", required = false)
    Number getMaxSelectNum();

    @XBridgeParamField(isGetter = true, keyPath = "minHeight", required = false)
    Number getMinHeight();

    @XBridgeParamField(isGetter = true, keyPath = "minWidth", required = false)
    Number getMinWidth();

    @XBridgeParamField(isGetter = true, keyPath = "needCut", required = true)
    boolean getNeedCut();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    Number getSource();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "isMultiSelect", required = false)
    boolean isMultiSelect();
}
