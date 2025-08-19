package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0N4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC592200N4l extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "session_id", required = true)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "stage", required = false)
    String getStage();
}
