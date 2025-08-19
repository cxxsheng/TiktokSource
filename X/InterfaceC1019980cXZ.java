package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0cXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1019980cXZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "autoFind", required = false)
    Boolean getAutoFind();

    @XBridgeParamField(isGetter = true, keyPath = "chainLength", required = false)
    Number getChainLength();

    @XBridgeParamField(isGetter = true, keyPath = "isDomainStandard", required = false)
    Boolean isDomainStandard();
}
