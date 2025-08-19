package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC501501qc extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enable", required = true)
    boolean getEnable();

    @XBridgeParamField(isGetter = true, keyPath = "room_id", required = true)
    String getRoomId();
}
