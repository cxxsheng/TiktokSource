package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1211720hWp extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enable_new_error_code", required = false)
    Boolean getEnableNewErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = false)
    String getSessionid();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = false)
    @XBridgeStringEnum(option = {"horizontal", "horizontal_v2", "mix", "remaining"})
    String getType();
}
