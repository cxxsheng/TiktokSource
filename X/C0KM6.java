package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KM6, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KM6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "alreadyLoggedIn", required = false)
    Boolean getAlreadyLoggedIn();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "status", required = true)
    @XBridgeStringEnum(option = {"cancelled", "loggedIn"})
    String getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "alreadyLoggedIn", required = false)
    void setAlreadyLoggedIn(Boolean bool);

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "status", required = true)
    @XBridgeStringEnum(option = {"cancelled", "loggedIn"})
    void setStatus(String str);
}
