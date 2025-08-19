package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20829716We extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "duration", required = false)
    Number getDuration();

    @XBridgeParamField(isGetter = true, keyPath = "enableBlockGC", required = false)
    Boolean getEnableBlockGC();

    @XBridgeParamField(isGetter = true, keyPath = "enableCloseClassVerify", required = false)
    Boolean getEnableCloseClassVerify();

    @XBridgeParamField(isGetter = true, keyPath = "enableJato", required = false)
    Boolean getEnableJato();
}
