package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.14X0, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14X0 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "pinnedAwemeIds", primitiveClassType = String.class, required = true)
    List<String> getPinnedAwemeIds();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();
}
