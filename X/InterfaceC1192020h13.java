package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0h13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1192020h13 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "canPlay", required = true)
    boolean getCanPlay();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    Number getSessionId();
}
