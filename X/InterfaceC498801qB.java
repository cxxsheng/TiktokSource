package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC498801qB extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    String getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(String str);
}
