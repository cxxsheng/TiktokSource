package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0f7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119300f7l extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "consumerScene", required = true)
    String getConsumerScene();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = false)
    String getSource();
}
