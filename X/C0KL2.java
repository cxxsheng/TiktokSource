package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KL2, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KL2 extends XBaseParamModel {
    @XBridgeStringEnum(option = {"all", "image", UGCMonitor.TYPE_VIDEO})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "assetType", required = true)
    String getAssetType();

    @XBridgeParamField(isGetter = true, keyPath = "cameraTips", required = false)
    String getCameraTips();

    @XBridgeStringEnum(option = {"images", "shoot", "record"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "defaultTab", required = true)
    String getDefaultTab();

    @XBridgeParamField(isGetter = true, keyPath = "instances", nestedClassType = C0KJQ.class, required = false)
    List<C0KJQ> getInstances();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "maxAssetCount", required = true)
    Number getMaxAssetCount();

    @XBridgeParamField(isGetter = true, keyPath = "requestLocationInfo", required = false)
    Boolean getRequestLocationInfo();

    @XBridgeParamField(isGetter = true, keyPath = "track", nestedClassType = C0KJT.class, required = true)
    C0KJT getTrack();

    @XBridgeParamField(isGetter = true, keyPath = "videoConfig", nestedClassType = C0KLB.class, required = false)
    C0KLB getVideoConfig();
}
