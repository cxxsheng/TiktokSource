package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122610fD6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "value", required = true)
    Number getValue();

    @XBridgeParamField(isGetter = false, keyPath = "value", required = true)
    void setValue(Number number);
}
