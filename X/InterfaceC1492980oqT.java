package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492980oqT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "play_status", required = true)
    String getPlayStatus();

    @XBridgeParamField(isGetter = false, keyPath = "play_status", required = true)
    void setPlayStatus(String str);
}
