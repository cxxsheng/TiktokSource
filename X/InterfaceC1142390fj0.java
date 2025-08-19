package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1142390fj0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isEnabled", required = true)
    Number isEnabled();

    @XBridgeParamField(isGetter = false, keyPath = "isEnabled", required = true)
    void setEnabled(Number number);
}
