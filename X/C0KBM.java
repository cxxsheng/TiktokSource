package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KBM, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KBM extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, primitiveClassType = String.class, required = true)
    List<String> getContent();

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_CONTENT, primitiveClassType = String.class, required = true)
    void setContent(List<String> list);
}
