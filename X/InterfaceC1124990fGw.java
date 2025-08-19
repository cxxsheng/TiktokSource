package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0fGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124990fGw extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "value", required = true)
    Map<String, Object> getValue();

    @XBridgeParamField(isGetter = false, keyPath = "value", required = true)
    void setValue(Map<String, ? extends Object> map);
}
