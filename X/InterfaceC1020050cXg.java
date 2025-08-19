package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0cXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1020050cXg extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
    Map<String, Object> getResult();

    @XBridgeParamField(isGetter = false, keyPath = "result", required = false)
    void setResult(Map<String, ? extends Object> map);
}
