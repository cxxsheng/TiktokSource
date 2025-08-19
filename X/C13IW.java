package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.13IW, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13IW extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "poiEnterID", required = true)
    String getPoiEnterID();

    @XBridgeParamField(isGetter = true, keyPath = "poiID", required = true)
    String getPoiID();

    @XBridgeParamField(isGetter = true, keyPath = "spuList", nestedClassType = C13IY.class, required = true)
    List<C13IY> getSpuList();
}
