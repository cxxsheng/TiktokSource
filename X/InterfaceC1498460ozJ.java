package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0ozJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498460ozJ extends XBaseModel {
    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disableSwipe", required = false)
    Number getDisableSwipe();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "navBtnType", required = false)
    @XBridgeStringEnum(option = {"collect", "report", "share"})
    String getNavBtnType();
}
