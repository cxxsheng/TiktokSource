package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0m8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1388700m8H extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "callID", required = true)
    String getCallID();

    @XBridgeParamField(isGetter = true, keyPath = "effectID", required = true)
    String getEffectID();
}
