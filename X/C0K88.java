package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0K88, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K88 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "abKeys", primitiveClassType = String.class, required = true)
    List<String> getAbKeys();

    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();
}
