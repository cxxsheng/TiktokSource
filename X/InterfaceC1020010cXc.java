package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0cXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1020010cXc extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", primitiveClassType = boolean.class, required = true)
    Map<String, Boolean> getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", primitiveClassType = boolean.class, required = true)
    void setResult(Map<String, Boolean> map);
}
