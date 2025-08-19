package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20775016Bd extends XBaseParamModel {
    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "forceLocate", required = false)
    Number getForceLocate();

    @XBridgeParamField(isGetter = true, keyPath = "forceLocateAuth", required = false)
    String getForceLocateAuth();

    @XBridgeParamField(isGetter = true, keyPath = "silent", required = true)
    Number getSilent();

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "isLegitimate", required = false)
    Number isLegitimate();
}
