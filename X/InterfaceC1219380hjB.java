package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1219380hjB extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);
}
