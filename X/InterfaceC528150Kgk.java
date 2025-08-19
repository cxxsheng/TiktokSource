package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0Kgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC528150Kgk extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientKey", required = true)
    String getClientKey();

    @XBridgeParamField(isGetter = true, keyPath = "openIds", primitiveClassType = String.class, required = true)
    List<String> getOpenIds();
}
