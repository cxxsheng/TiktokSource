package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0p5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1502540p5t extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "phoneNumber", required = true)
    String getPhoneNumber();
}
