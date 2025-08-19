package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.14Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20322814Xf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cardKey", required = true)
    String getCardKey();

    @XBridgeParamField(isGetter = true, keyPath = "sessionID", required = true)
    String getSessionID();
}
