package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0orS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493590orS extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    String getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(String str);
}
