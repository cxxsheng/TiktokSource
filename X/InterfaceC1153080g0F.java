package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0g0F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1153080g0F extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    String getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(String str);
}
