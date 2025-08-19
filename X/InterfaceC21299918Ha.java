package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21299918Ha extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "checkPermission", nestedClassType = InterfaceC1518390pVS.class, required = true)
    InterfaceC1518390pVS getCheckPermission();

    @XBridgeParamField(isGetter = true, keyPath = "city_code", required = false)
    String getCityCode();

    @XBridgeParamField(isGetter = true, keyPath = "city_name", required = false)
    String getCityName();

    @XBridgeParamField(isGetter = true, keyPath = "getCurrentGCJLocation", nestedClassType = InterfaceC21300018Hb.class, required = false)
    InterfaceC21300018Hb getGetCurrentGCJLocation();

    @XBridgeParamField(isGetter = true, keyPath = "sort_by", required = false)
    String getSortBy();

    @XBridgeParamField(isGetter = false, keyPath = "checkPermission", nestedClassType = InterfaceC1518390pVS.class, required = true)
    void setCheckPermission(InterfaceC1518390pVS interfaceC1518390pVS);

    @XBridgeParamField(isGetter = false, keyPath = "city_code", required = false)
    void setCityCode(String str);

    @XBridgeParamField(isGetter = false, keyPath = "city_name", required = false)
    void setCityName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "getCurrentGCJLocation", nestedClassType = InterfaceC21300018Hb.class, required = false)
    void setGetCurrentGCJLocation(InterfaceC21300018Hb interfaceC21300018Hb);

    @XBridgeParamField(isGetter = false, keyPath = "sort_by", required = false)
    void setSortBy(String str);
}
