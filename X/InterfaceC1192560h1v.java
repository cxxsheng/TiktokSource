package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0h1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1192560h1v extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "btmId", required = true)
    String getBtmId();

    @XBridgeParamField(isGetter = true, keyPath = "dcmId", required = false)
    String getDcmId();

    @XBridgeParamField(isGetter = true, keyPath = "eventName", required = true)
    String getEventName();

    @XBridgeParamField(isGetter = true, keyPath = "eventType", required = true)
    Number getEventType();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    String getParams();
}
