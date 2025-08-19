package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0cXS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1019910cXS extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = false, keyPath = "params", required = true)
    void setParams(Map<String, ? extends Object> map);
}
