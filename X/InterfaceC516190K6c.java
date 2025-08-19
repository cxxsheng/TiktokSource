package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;

@XBridgeParamModel
/* renamed from: X.0K6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516190K6c extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "poiInfo", required = false)
    Object getPoiInfo();

    @XBridgeParamField(isGetter = true, keyPath = "productInfo", required = false)
    Object getProductInfo();

    @XBridgeParamField(isGetter = true, keyPath = "publishParams", required = false)
    Object getPublishParams();

    @XBridgeParamField(isGetter = true, keyPath = "shootWay", required = true)
    String getShootWay();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = false)
    Object getText();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", required = false)
    Object getTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = UGCMonitor.TYPE_VIDEO, required = true)
    Object getVideo();
}
