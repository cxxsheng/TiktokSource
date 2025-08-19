package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0oz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498290oz2 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "bottomNavigationBarHidden", required = false)
    Number getBottomNavigationBarHidden();

    @XBridgeParamField(isGetter = true, keyPath = "navBarColor", required = false)
    String getNavBarColor();

    @XBridgeParamField(isGetter = true, keyPath = "statusBarBgColor", required = false)
    String getStatusBarBgColor();

    @XBridgeParamField(isGetter = true, keyPath = "statusBarHidden", required = false)
    Number getStatusBarHidden();

    @XBridgeParamField(isGetter = true, keyPath = "statusFontMode", required = false)
    String getStatusFontMode();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "titleColor", required = false)
    String getTitleColor();
}
