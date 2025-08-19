package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0oz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498330oz6 extends XBaseModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disableBackPress", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getDisableBackPress();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disableBounce", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getDisableBounce();
}
