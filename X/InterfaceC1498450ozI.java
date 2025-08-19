package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0ozI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498450ozI extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "navBarColor", required = false)
    String getNavBarColor();

    @XBridgeParamField(isGetter = true, keyPath = "statusBarBgColor", required = false)
    String getStatusBarBgColor();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "statusFontMode", required = false)
    @XBridgeStringEnum(option = {"dark", "light"})
    String getStatusFontMode();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "titleColor", required = false)
    String getTitleColor();
}
