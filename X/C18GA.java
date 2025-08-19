package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18GA, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18GA extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "channelId", required = true)
    String getChannelId();

    @XBridgeParamField(isGetter = true, keyPath = "subcategoryId", required = true)
    String getSubcategoryId();

    @XBridgeParamField(isGetter = true, keyPath = "subcategoryName", required = true)
    String getSubcategoryName();

    @XBridgeParamField(isGetter = true, keyPath = "subscribeStatus", required = true)
    Boolean getSubscribeStatus();

    @XBridgeParamField(isGetter = false, keyPath = "channelId", required = true)
    void setChannelId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "subcategoryId", required = true)
    void setSubcategoryId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "subcategoryName", required = true)
    void setSubcategoryName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "subscribeStatus", required = true)
    void setSubscribeStatus(Boolean bool);
}
