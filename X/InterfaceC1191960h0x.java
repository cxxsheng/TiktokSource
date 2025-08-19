package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0h0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1191960h0x extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "position", required = false)
    Number getPosition();

    @XBridgeParamField(isGetter = true, keyPath = "storage_data", required = false)
    Map<String, Object> getStorage_data();

    @XBridgeParamField(isGetter = true, keyPath = "storage_key", required = false)
    String getStorage_key();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    Number getType();
}
