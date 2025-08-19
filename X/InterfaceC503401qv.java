package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC503401qv extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "room_id", required = true)
    String getRoomId();

    @XBridgeParamField(isGetter = true, keyPath = "is_full", required = true)
    Number isFull();
}
