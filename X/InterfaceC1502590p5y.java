package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0p5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1502590p5y extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "phoneNumber", required = true)
    String getPhoneNumber();
}
