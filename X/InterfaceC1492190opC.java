package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0opC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492190opC extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweType", required = true)
    Number getAweType();

    @XBridgeParamField(isGetter = true, keyPath = "msgType", required = true)
    Number getMsgType();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();
}
