package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0KFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518600KFj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "distance", required = true)
    Number getDistance();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_MESSAGE_ID, required = false)
    String getMessageId();
}
