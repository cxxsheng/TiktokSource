package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC515980K5h extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "realtime_user_actions", required = true)
    String getRealtimeUserActions();

    @XBridgeParamField(isGetter = false, keyPath = "realtime_user_actions", required = true)
    void setRealtimeUserActions(String str);
}
