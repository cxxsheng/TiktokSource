package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.023D, reason: invalid class name */
/* loaded from: classes.dex */
public interface C023D extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "hasMoreUser", required = false)
    Boolean getHasMoreUser();

    @XBridgeParamField(isGetter = true, keyPath = "initialUid", required = false)
    String getInitialUid();

    @XBridgeParamField(isGetter = true, keyPath = "loadedUsersInfo", required = true)
    String getLoadedUsersInfo();

    @XBridgeParamField(isGetter = true, keyPath = "nextCursor", required = false)
    String getNextCursor();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
