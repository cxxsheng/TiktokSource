package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0pGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1509050pGO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "domain", required = false)
    String getDomain();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();
}
