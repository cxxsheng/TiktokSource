package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@XBridgeParamModel
/* renamed from: X.0oxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497180oxF extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "prefetchTag", required = true)
    String getPrefetchTag();

    @XBridgeParamField(isGetter = true, keyPath = MiPushCommandMessage.KEY_REASON, required = false)
    String getReason();

    @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
    String getResult();
}
