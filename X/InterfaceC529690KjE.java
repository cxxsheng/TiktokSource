package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC529690KjE extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conId", required = true)
    String getConId();

    @XBridgeParamField(isGetter = true, keyPath = "conShortId", required = true)
    String getConShortId();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TOPIC, required = false)
    Map<String, Object> getTopic();

    @XBridgeParamField(isGetter = true, keyPath = "topicId", required = false)
    String getTopicId();

    @XBridgeParamField(isGetter = true, keyPath = "topicTitle", required = false)
    String getTopicTitle();

    @XBridgeParamField(isGetter = true, keyPath = "isDeleteAllTopic", required = true)
    boolean isDeleteAllTopic();
}
