package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0K8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516910K8w extends XBaseParamModel {
    @XBridgeStringEnum(option = {"ADD", "UPDATE"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "actionType", required = true)
    String getActionType();

    @XBridgeParamField(isGetter = true, keyPath = "conversationShortId", required = true)
    String getConversationShortId();

    @XBridgeParamField(isGetter = true, keyPath = "emojiIdNameList", nestedClassType = InterfaceC516930K8y.class, required = false)
    List<InterfaceC516930K8y> getEmojiIdNameList();

    @XBridgeParamField(isGetter = true, keyPath = "resourceId", required = true)
    String getResourceId();

    @XBridgeParamField(isGetter = true, keyPath = "version", required = false)
    String getVersion();
}
