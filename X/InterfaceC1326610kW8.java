package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0kW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1326610kW8 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isReady", required = true)
    Boolean isReady();

    @XBridgeParamField(isGetter = false, keyPath = "isReady", required = true)
    void setReady(Boolean bool);
}
