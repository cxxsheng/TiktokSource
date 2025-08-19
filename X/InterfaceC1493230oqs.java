package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493230oqs extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    String getToken();

    @XBridgeParamField(isGetter = false, keyPath = "token", required = true)
    void setToken(String str);
}
