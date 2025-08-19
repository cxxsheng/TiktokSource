package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.16BZ, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16BZ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "city_code", required = false)
    String getCityCode();

    @XBridgeParamField(isGetter = true, keyPath = "city_name", required = false)
    String getCityName();

    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "data", nestedClassType = InterfaceC20774916Bc.class, required = false)
    InterfaceC20774916Bc getData();

    @XBridgeParamField(isGetter = true, keyPath = "desc", required = false)
    String getDesc();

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

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "data", nestedClassType = InterfaceC20774916Bc.class, required = false)
    void setData(InterfaceC20774916Bc interfaceC20774916Bc);

    @XBridgeParamField(isGetter = false, keyPath = "desc", required = false)
    void setDesc(String str);

    @XBridgeParamField(isGetter = false, keyPath = "latitude", required = false)
    void setLatitude(String str);

    @XBridgeParamField(isGetter = false, keyPath = "longitude", required = false)
    void setLongitude(String str);

    @XBridgeParamField(isGetter = false, keyPath = "is_pop_select", required = false)
    void setPopSelect(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "real_city_name", required = false)
    void setRealCityName(String str);
}
