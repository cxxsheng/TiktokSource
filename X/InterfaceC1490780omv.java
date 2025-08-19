package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0omv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1490780omv extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cps_info", required = false)
    String getCpsInfo();

    @XBridgeParamField(isGetter = true, keyPath = "poi_content_extra", required = false)
    String getPoiContentExtra();

    @XBridgeParamField(isGetter = true, keyPath = "poi_list_info", required = false)
    String getPoiListInfo();

    @XBridgeParamField(isGetter = true, keyPath = "poi_market_cps_info", required = false)
    String getPoiMarketCpsInfo();

    @XBridgeParamField(isGetter = true, keyPath = "poi_publish_param", required = false)
    Map<String, Object> getPoiPublishParam();

    @XBridgeParamField(isGetter = true, keyPath = "poi_publish_type", required = false)
    String getPoiPublishType();
}
