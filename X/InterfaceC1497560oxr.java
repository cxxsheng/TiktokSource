package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0oxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497560oxr extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "isCached", required = false)
    Boolean isCached();
}
