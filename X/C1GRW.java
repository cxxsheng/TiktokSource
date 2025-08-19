package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1GRW, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GRW extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchorId", required = false)
    String getAnchorId();

    @XBridgeParamField(isGetter = true, keyPath = "businessType", required = false)
    String getBusinessType();

    @XBridgeParamField(isGetter = true, keyPath = "category", required = false)
    Map<String, Object> getCategory();

    @XBridgeParamField(isGetter = true, keyPath = "eventType", required = false)
    String getEventType();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = false)
    Map<String, Object> getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "metric", required = false)
    Map<String, Object> getMetric();

    @XBridgeParamField(isGetter = true, keyPath = "productId", required = false)
    String getProductId();

    @XBridgeParamField(isGetter = true, keyPath = "roomId", required = false)
    String getRoomId();

    @XBridgeParamField(isGetter = true, keyPath = "step", required = false)
    String getStep();

    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = false)
    String getTraceId();
}
