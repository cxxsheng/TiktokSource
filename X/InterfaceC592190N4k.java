package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0N4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC592190N4k extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "common", required = false)
    Map<String, Object> getCommon();

    @XBridgeParamField(isGetter = true, keyPath = "stages", required = false)
    List<Object> getStages();

    @XBridgeParamField(isGetter = false, keyPath = "common", required = false)
    void setCommon(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "stages", required = false)
    void setStages(List<? extends Object> list);
}
