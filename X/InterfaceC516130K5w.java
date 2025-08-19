package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516130K5w extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "appId", required = true)
    String getAppId();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();
}
