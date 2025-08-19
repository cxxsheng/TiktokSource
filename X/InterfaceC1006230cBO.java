package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0cBO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006230cBO extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_TITLE, required = true)
    void setTitle(String str);
}
