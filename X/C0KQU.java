package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0KQU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KQU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conId", required = true)
    String getConId();

    @XBridgeParamField(isGetter = true, keyPath = "conShortId", required = true)
    String getConShortId();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = false)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "enable", required = true)
    boolean getEnable();

    @XBridgeParamField(isGetter = true, keyPath = "userId", required = true)
    String getUserId();
}
