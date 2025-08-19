package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18Fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21296818Fv extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bulletContent", required = true)
    String getBulletContent();

    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "messageUuid", required = true)
    String getMessageUuid();
}
