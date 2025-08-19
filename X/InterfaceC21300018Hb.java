package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21300018Hb extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "city_code", required = false)
    String getCityCode();

    @XBridgeParamField(isGetter = true, keyPath = "city_name", required = false)
    String getCityName();

    @XBridgeParamField(isGetter = true, keyPath = "latitude", required = false)
    String getLatitude();

    @XBridgeParamField(isGetter = true, keyPath = "longitude", required = false)
    String getLongitude();

    @XBridgeParamField(isGetter = true, keyPath = "real_city_name", required = false)
    String getRealCityName();

    @XBridgeParamField(isGetter = true, keyPath = "is_pop_select", required = false)
    Number isPopSelect();

    @XBridgeParamField(isGetter = false, keyPath = "city_code", required = false)
    void setCityCode(String str);

    @XBridgeParamField(isGetter = false, keyPath = "city_name", required = false)
    void setCityName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "latitude", required = false)
    void setLatitude(String str);

    @XBridgeParamField(isGetter = false, keyPath = "longitude", required = false)
    void setLongitude(String str);

    @XBridgeParamField(isGetter = false, keyPath = "is_pop_select", required = false)
    void setPopSelect(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "real_city_name", required = false)
    void setRealCityName(String str);
}
