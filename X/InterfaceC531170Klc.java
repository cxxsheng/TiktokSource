package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Klc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC531170Klc extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "logType", required = true)
    String getLogType();

    @XBridgeParamField(isGetter = true, keyPath = "service", required = false)
    String getService();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = false)
    Number getStatus();

    @XBridgeParamField(isGetter = true, keyPath = "value", required = false)
    Map<String, Object> getValue();
}
