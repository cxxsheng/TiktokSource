package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0op5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492120op5 extends XBaseResultModel {
    @XBridgeIntEnum(option = {1, 0})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeIntEnum(option = {1, 0})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);
}
