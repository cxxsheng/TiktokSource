package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1142120fiZ extends XBaseResultModel {
    @XBridgeIntEnum(option = {0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "result", required = false)
    Number getResult();

    @XBridgeIntEnum(option = {0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "result", required = false)
    void setResult(Number number);
}
