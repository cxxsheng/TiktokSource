package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC533840Kpv extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "secUserId", required = true)
    String getSecUserId();

    @XBridgeParamField(isGetter = true, keyPath = "userId", required = true)
    String getUserId();
}
