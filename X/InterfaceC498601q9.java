package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.01q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC498601q9 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "room_id", required = true)
    String getRoomId();

    @XBridgeParamField(isGetter = false, keyPath = "room_id", required = true)
    void setRoomId(String str);
}
