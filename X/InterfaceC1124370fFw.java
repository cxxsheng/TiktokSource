package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124370fFw extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "secUserId", required = true)
    String getSecUserId();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = true)
    String getUid();
}
