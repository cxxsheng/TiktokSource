package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0cXW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1019950cXW extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "chain", required = true)
    Map<String, Object> getChain();

    @XBridgeParamField(isGetter = false, keyPath = "chain", required = true)
    void setChain(Map<String, ? extends Object> map);
}
