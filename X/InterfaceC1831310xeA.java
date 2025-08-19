package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0xeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1831310xeA extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationIDs", primitiveClassType = String.class, required = true)
    List<String> getConversationIDs();

    @XBridgeParamField(isGetter = true, keyPath = "isWidgetInstalled", required = true)
    Boolean isWidgetInstalled();

    @XBridgeParamField(isGetter = false, keyPath = "conversationIDs", primitiveClassType = String.class, required = true)
    void setConversationIDs(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "isWidgetInstalled", required = true)
    void setWidgetInstalled(Boolean bool);
}
