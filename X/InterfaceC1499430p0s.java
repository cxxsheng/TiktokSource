package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0p0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499430p0s extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationInfo", required = true)
    Map<String, Object> getConversationInfo();

    @XBridgeParamField(isGetter = false, keyPath = "conversationInfo", required = true)
    void setConversationInfo(Map<String, ? extends Object> map);
}
