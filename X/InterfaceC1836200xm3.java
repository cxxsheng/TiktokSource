package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1836200xm3 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Boolean getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Boolean bool);
}
