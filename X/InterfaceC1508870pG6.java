package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0pG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1508870pG6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "eventName", required = true)
    String getEventName();

    @XBridgeParamField(isGetter = false, keyPath = "eventName", required = true)
    void setEventName(String str);
}
