package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0f7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119290f7k extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "consumerScene", required = true)
    String getConsumerScene();

    @XBridgeParamField(isGetter = true, keyPath = "signalInfo", nestedClassType = InterfaceC1119310f7m.class, required = true)
    InterfaceC1119310f7m getSignalInfo();

    @XBridgeParamField(isGetter = false, keyPath = "consumerScene", required = true)
    void setConsumerScene(String str);

    @XBridgeParamField(isGetter = false, keyPath = "signalInfo", nestedClassType = InterfaceC1119310f7m.class, required = true)
    void setSignalInfo(InterfaceC1119310f7m interfaceC1119310f7m);
}
