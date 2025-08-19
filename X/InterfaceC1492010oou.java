package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492010oou extends XBaseResultModel {
    @XBridgeIntEnum(option = {0, 1, 2, 3})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = true)
    Number getType();

    @XBridgeIntEnum(option = {0, 1, 2, 3})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "type", required = true)
    void setType(Number number);
}
