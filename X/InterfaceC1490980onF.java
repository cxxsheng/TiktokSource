package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0onF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1490980onF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "identifier", required = true)
    String getIdentifier();

    @XBridgeParamField(isGetter = true, keyPath = "info", required = true)
    Map<String, Object> getInfo();
}
