package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1126540fJR extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "state", required = true)
    String getState();

    @XBridgeParamField(isGetter = false, keyPath = "state", required = true)
    void setState(String str);
}
