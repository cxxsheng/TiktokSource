package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0m7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1388470m7u extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "effectID", required = true)
    String getEffectID();

    @XBridgeParamField(isGetter = true, keyPath = "end", required = true)
    Number getEnd();

    @XBridgeParamField(isGetter = true, keyPath = "start", required = true)
    Number getStart();

    @XBridgeParamField(isGetter = true, keyPath = "x", required = true)
    Number getX();

    @XBridgeParamField(isGetter = true, keyPath = "y", required = true)
    Number getY();
}
