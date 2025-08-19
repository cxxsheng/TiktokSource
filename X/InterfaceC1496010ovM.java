package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ovM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496010ovM extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    Number getToken();

    @XBridgeParamField(isGetter = false, keyPath = "token", required = true)
    void setToken(Number number);
}
