package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0ozK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498470ozK extends XBaseModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disableSwipe", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getDisableSwipe();

    @XBridgeStringEnum(option = {"collect", "report", "share"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "navBtnType", required = false)
    String getNavBtnType();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "shouldFullScreen", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getShouldFullScreen();
}
