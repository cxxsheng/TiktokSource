package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0fEC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1123290fEC extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientData", required = false)
    Map<String, Object> getClientData();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "serverData", required = false)
    Map<String, Object> getServerData();
}
