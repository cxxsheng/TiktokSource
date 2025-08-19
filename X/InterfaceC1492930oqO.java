package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0oqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492930oqO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "pop_id", required = true)
    Number getPopId();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();
}
