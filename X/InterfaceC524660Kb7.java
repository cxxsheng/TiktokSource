package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC524660Kb7 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "roomId", required = true)
    String getRoomId();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();
}
