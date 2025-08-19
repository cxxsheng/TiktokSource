package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.12Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19816112Yi extends XBaseParamModel {
    @XBridgeStringEnum(option = {"magnify", "push"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "animation", required = false)
    String getAnimation();

    @XBridgeParamField(isGetter = true, keyPath = "awemeIndex", required = true)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "businessExtra", required = false)
    Map<String, Object> getBusinessExtra();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "componentId", required = true)
    String getComponentId();

    @XBridgeStringEnum(option = {"default", "collect"})
    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "default", type = DefaultType.STRING), isEnum = true, isGetter = true, keyPath = "detailType", required = false)
    String getDetailType();

    @XBridgeStringEnum(option = {UGCMonitor.TYPE_VIDEO, "live"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "hunterType", required = true)
    String getHunterType();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "sessionId", required = true)
    String getSessionId();
}
