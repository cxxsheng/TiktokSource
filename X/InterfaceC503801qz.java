package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC503801qz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "icon_url", required = true)
    String getIconUrl();

    @XBridgeParamField(isGetter = true, keyPath = "room_id", required = true)
    String getRoomId();
}
