package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0p8E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1503990p8E extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessId", required = true)
    String getBusinessId();

    @XBridgeParamField(isGetter = true, keyPath = "componentId", required = true)
    String getComponentId();

    @XBridgeParamField(isGetter = true, keyPath = "consumeType", required = true)
    Number getConsumeType();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "needLogin", required = false)
    Boolean getNeedLogin();

    @XBridgeParamField(isGetter = true, keyPath = "needOpenSidebar", required = false)
    Boolean getNeedOpenSidebar();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "strengthenIconUrlDark", required = false)
    String getStrengthenIconUrlDark();

    @XBridgeParamField(isGetter = true, keyPath = "strengthenIconUrlLight", required = false)
    String getStrengthenIconUrlLight();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();
}
