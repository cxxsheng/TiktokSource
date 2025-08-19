package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0gk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1181450gk0 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "feedType", required = false)
    Number getFeedType();

    @XBridgeParamField(isGetter = true, keyPath = "tabName", required = false)
    String getTabName();

    @XBridgeParamField(isGetter = true, keyPath = "tabType", required = true)
    String getTabType();

    @XBridgeParamField(isGetter = false, keyPath = "feedType", required = false)
    void setFeedType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "tabName", required = false)
    void setTabName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "tabType", required = true)
    void setTabType(String str);
}
