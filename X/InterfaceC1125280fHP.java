package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0fHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1125280fHP extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "enable", required = false)
    Boolean getEnable();

    @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
    Map<String, Object> getResult();

    @XBridgeParamField(isGetter = false, keyPath = "enable", required = false)
    void setEnable(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "result", required = false)
    void setResult(Map<String, ? extends Object> map);
}
