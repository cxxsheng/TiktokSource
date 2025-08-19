package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21295918Fm extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Boolean getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Boolean bool);
}
