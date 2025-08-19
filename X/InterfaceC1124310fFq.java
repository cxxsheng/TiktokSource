package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124310fFq extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "value", required = false)
    Object getValue();

    @XBridgeParamField(isGetter = false, keyPath = "value", required = false)
    void setValue(Object obj);
}
