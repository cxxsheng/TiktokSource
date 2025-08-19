package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0otR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1494820otR extends XBaseParamModel {
    @XBridgeIntEnum(option = {1, 10, 20})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "priority", required = true)
    Number getPriority();

    @XBridgeParamField(isGetter = true, keyPath = "uniqueKey", required = true)
    String getUniqueKey();
}
