package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.1ArI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2196611ArI extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "active_pop_status", required = false)
    @XBridgeStringEnum(option = {"select_no_ask_again", "cancel_no_ask_again"})
    String getActivePopStatus();

    @XBridgeParamField(isGetter = true, keyPath = "click_area", required = true)
    String getClickArea();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "active_pop_status", required = false)
    @XBridgeStringEnum(option = {"select_no_ask_again", "cancel_no_ask_again"})
    void setActivePopStatus(String str);

    @XBridgeParamField(isGetter = false, keyPath = "click_area", required = true)
    void setClickArea(String str);
}
