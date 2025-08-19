package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.18HW, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18HW extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bodyHeightMatchParent", required = false)
    Boolean getBodyHeightMatchParent();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(intValue = 0, type = DefaultType.INT), isEnum = true, isGetter = true, keyPath = "buttonStyle", required = false)
    @XBridgeIntEnum(option = {0, 1, 2})
    Number getButtonStyle();

    @XBridgeParamField(isGetter = true, keyPath = "cancelText", required = false)
    String getCancelText();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "cancelable", required = false)
    boolean getCancelable();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(intValue = 0, type = DefaultType.INT), isEnum = true, isGetter = true, keyPath = "closeIconStyle", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getCloseIconStyle();

    @XBridgeParamField(isGetter = true, keyPath = "confirmText", required = false)
    String getConfirmText();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = false)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "contentMoreThanTwoLines", required = false)
    Boolean getContentMoreThanTwoLines();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "forceHideCloseIcon", required = false)
    boolean getForceHideCloseIcon();

    @XBridgeParamField(isGetter = true, keyPath = "iconDataUrl", required = false)
    String getIconDataUrl();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(intValue = 0, type = DefaultType.INT), isEnum = true, isGetter = true, keyPath = "iconStyle", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getIconStyle();

    @XBridgeParamField(isGetter = true, keyPath = "imageSize", nestedClassType = InterfaceC21297618Gd.class, required = false)
    InterfaceC21297618Gd getImageSize();

    @XBridgeParamField(isGetter = true, keyPath = "neutralText", required = false)
    String getNeutralText();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "showCloseIcon", required = false)
    boolean getShowCloseIcon();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
