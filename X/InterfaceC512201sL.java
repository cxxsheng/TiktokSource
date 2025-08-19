package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC512201sL extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "room_state", required = true)
    Number getRoomState();

    @XBridgeParamField(isGetter = false, keyPath = "room_state", required = true)
    void setRoomState(Number number);
}
