package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC533790Kpq extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "message_id", required = true)
    String getMessageId();

    @XBridgeParamField(isGetter = true, keyPath = "result", required = true)
    Number getResult();
}
