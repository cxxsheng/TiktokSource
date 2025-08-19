package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0LAP, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LAP extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "icon", required = true)
    String getIcon();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    Number getSource();

    @XBridgeParamField(isGetter = true, keyPath = "tag", required = true)
    String getTag();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();
}
