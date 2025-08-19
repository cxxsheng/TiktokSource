package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fHF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1125180fHF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "follow_str", required = false)
    String getFollow_str();

    @XBridgeParamField(isGetter = true, keyPath = "sec_user_id", required = false)
    String getSec_user_id();

    @XBridgeParamField(isGetter = true, keyPath = "user_id", required = false)
    String getUser_id();
}
