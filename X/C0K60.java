package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K60, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K60 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationShortId", required = true)
    String getConversationShortId();

    @XBridgeParamField(isGetter = true, keyPath = "logMap", nestedClassType = InterfaceC516140K5x.class, required = false)
    InterfaceC516140K5x getLogMap();

    @XBridgeParamField(isGetter = true, keyPath = "resourceId", required = true)
    String getResourceId();
}
