package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0m8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1388850m8W extends XBaseResultModel {
    @XBridgeIntEnum(option = {0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "state", required = true)
    Number getState();

    @XBridgeIntEnum(option = {0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "state", required = true)
    void setState(Number number);
}
