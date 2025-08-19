package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0oz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498340oz7 extends XBaseModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disableMaskClickClose", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getDisableMaskClickClose();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "enableInterceptTouchEvent", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getEnableInterceptTouchEvent();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "enablePullDownClose", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getEnablePullDownClose();
}
