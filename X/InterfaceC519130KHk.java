package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC519130KHk extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "degrade_reason", required = false)
    String getDegradeReason();

    @XBridgeParamField(isGetter = true, keyPath = "mini_app_url", required = true)
    String getMiniAppUrl();

    @XBridgeParamField(isGetter = true, keyPath = "miniapp_schema", required = false)
    String getMiniappSchema();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();
}
