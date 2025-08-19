package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KA4, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KA4 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatarUid", required = true)
    String getAvatarUid();

    @XBridgeParamField(isGetter = true, keyPath = "musicParam", nestedClassType = C0KA2.class, required = false)
    C0KA2 getMusicParam();

    @XBridgeParamField(isGetter = true, keyPath = "subTabList", nestedClassType = C0KA6.class, required = true)
    List<C0KA6> getSubTabList();

    @XBridgeParamField(isGetter = true, keyPath = "tabName", required = true)
    String getTabName();

    @XBridgeParamField(isGetter = true, keyPath = "trackInfo", required = true)
    String getTrackInfo();
}
