package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1121020fAX extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "key", required = true)
    @XBridgeStringEnum(option = {"LIVE_WIDGET", "ORDER_DETAIL_WIDGET", "SHOPPING_APP_WIDGET"})
    String getKey();
}
