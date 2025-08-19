package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1125530fHo extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "signInStatus", required = false)
    Boolean getSignInStatus();

    @XBridgeParamField(isGetter = false, keyPath = "signInStatus", required = false)
    void setSignInStatus(Boolean bool);
}
