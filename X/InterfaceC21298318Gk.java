package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21298318Gk extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "authenticationStatus", required = true)
    Number getAuthenticationStatus();

    @XBridgeParamField(isGetter = false, keyPath = "authenticationStatus", required = true)
    void setAuthenticationStatus(Number number);
}
