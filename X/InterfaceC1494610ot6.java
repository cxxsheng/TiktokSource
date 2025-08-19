package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ot6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1494610ot6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "active_pop_status", required = true)
    String getActivePopStatus();

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "luna_is_install", required = true)
    Number getLunaIsInstall();

    @XBridgeParamField(isGetter = false, keyPath = "active_pop_status", required = true)
    void setActivePopStatus(String str);

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "luna_is_install", required = true)
    void setLunaIsInstall(Number number);
}
