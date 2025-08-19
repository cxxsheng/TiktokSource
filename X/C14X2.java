package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.14X2, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14X2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "defaultLandingTab", required = true)
    Number getDefaultLandingTab();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "referString", required = true)
    String getReferString();

    @XBridgeParamField(isGetter = true, keyPath = "tabList", nestedClassType = C14X0.class, required = true)
    List<C14X0> getTabList();

    @XBridgeParamField(isGetter = true, keyPath = "targetPage", required = true)
    String getTargetPage();

    @XBridgeParamField(isGetter = true, keyPath = "targetPageTitle", required = true)
    String getTargetPageTitle();
}
