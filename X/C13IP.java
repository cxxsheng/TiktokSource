package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.13IP, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13IP extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cacheValidTime", required = false)
    Number getCacheValidTime();

    @XBridgeParamField(isGetter = true, keyPath = "extraMobParams", required = false)
    String getExtraMobParams();

    @XBridgeParamField(isGetter = true, keyPath = "fromScene", required = true)
    String getFromScene();

    @XBridgeParamField(isGetter = true, keyPath = "fromSubScene", required = false)
    String getFromSubScene();

    @XBridgeParamField(isGetter = true, keyPath = "pagePreloadExtraConfig", required = false)
    Map<String, Object> getPagePreloadExtraConfig();

    @XBridgeParamField(isGetter = true, keyPath = "pitayaBusinessName", required = true)
    String getPitayaBusinessName();

    @XBridgeParamField(isGetter = true, keyPath = "targetPage", required = true)
    String getTargetPage();

    @XBridgeParamField(isGetter = true, keyPath = "targetSchemas", primitiveClassType = String.class, required = true)
    List<String> getTargetSchemas();

    @XBridgeParamField(isGetter = true, keyPath = "triggerPitayaMode", required = false)
    String getTriggerPitayaMode();

    @XBridgeParamField(isGetter = true, keyPath = "isReleaseAfterUse", required = false)
    Boolean isReleaseAfterUse();
}
