package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0cLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1012350cLG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "initialData", required = true)
    Map<String, Object> getInitialData();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
