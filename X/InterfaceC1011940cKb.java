package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@XBridgeResultModel
/* renamed from: X.0cKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1011940cKb extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushCommandMessage.KEY_REASON, required = true)
    String getReason();

    @XBridgeParamField(isGetter = true, keyPath = "shouldBeControlled", required = true)
    Boolean getShouldBeControlled();

    @XBridgeParamField(isGetter = false, keyPath = MiPushCommandMessage.KEY_REASON, required = true)
    void setReason(String str);

    @XBridgeParamField(isGetter = false, keyPath = "shouldBeControlled", required = true)
    void setShouldBeControlled(Boolean bool);
}
