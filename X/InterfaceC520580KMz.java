package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520580KMz extends XBaseResultModel {
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeIntEnum(option = {1, 0, -1, -2})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);
}
