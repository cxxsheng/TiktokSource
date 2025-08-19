package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC528100Kgf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientKey", required = true)
    String getClientKey();

    @XBridgeParamField(isGetter = true, keyPath = "groupID", required = true)
    String getGroupID();

    @XBridgeParamField(isGetter = true, keyPath = "openID", required = true)
    String getOpenID();
}
