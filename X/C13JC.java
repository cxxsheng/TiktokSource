package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.13JC, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13JC extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "value", required = false)
    Object getValue();

    @XBridgeParamField(isGetter = true, keyPath = "valueMap", required = false)
    Map<String, Object> getValueMap();

    @XBridgeParamField(isGetter = false, keyPath = "value", required = false)
    void setValue(Object obj);

    @XBridgeParamField(isGetter = false, keyPath = "valueMap", required = false)
    void setValueMap(Map<String, ? extends Object> map);
}
