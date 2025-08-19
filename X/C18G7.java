package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.18G7, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18G7 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "disturbStatus", required = true)
    Boolean getDisturbStatus();

    @XBridgeParamField(isGetter = true, keyPath = "serviceAccountId", required = true)
    String getServiceAccountId();

    @XBridgeParamField(isGetter = true, keyPath = "subcategorySubscribeInfos", nestedClassType = C18GA.class, required = true)
    List<C18GA> getSubcategorySubscribeInfos();

    @XBridgeParamField(isGetter = true, keyPath = "subscribeStatus", required = true)
    Boolean getSubscribeStatus();

    @XBridgeParamField(isGetter = false, keyPath = "disturbStatus", required = true)
    void setDisturbStatus(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "serviceAccountId", required = true)
    void setServiceAccountId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "subcategorySubscribeInfos", nestedClassType = C18GA.class, required = true)
    void setSubcategorySubscribeInfos(List<? extends C18GA> list);

    @XBridgeParamField(isGetter = false, keyPath = "subscribeStatus", required = true)
    void setSubscribeStatus(Boolean bool);
}
