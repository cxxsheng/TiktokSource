package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hYH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1212620hYH extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "params", nestedClassType = InterfaceC1212630hYI.class, required = true)
    InterfaceC1212630hYI getParams();

    @XBridgeParamField(isGetter = true, keyPath = "schema_log_extra", required = false)
    Map<String, Object> getSchemaLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
