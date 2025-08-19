package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0f7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119430f7y extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "consumerScene", required = true)
    String getConsumerScene();

    @XBridgeParamField(isGetter = true, keyPath = "signalInfo", nestedClassType = InterfaceC1119440f7z.class, required = true)
    InterfaceC1119440f7z getSignalInfo();
}
