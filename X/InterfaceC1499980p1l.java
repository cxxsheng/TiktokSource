package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499980p1l extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "accessKey", required = true)
    String getAccessKey();

    @XBridgeParamField(isGetter = true, keyPath = "channel", required = true)
    String getChannel();
}
