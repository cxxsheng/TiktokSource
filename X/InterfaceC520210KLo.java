package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520210KLo extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "status", required = true)
    @XBridgeStringEnum(option = {"cancelled", "loggedOut"})
    String getStatus();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "status", required = true)
    @XBridgeStringEnum(option = {"cancelled", "loggedOut"})
    void setStatus(String str);
}
