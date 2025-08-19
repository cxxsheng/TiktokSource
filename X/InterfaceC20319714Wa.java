package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.14Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20319714Wa extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "activityName", required = true)
    String getActivityName();

    @XBridgeParamField(isGetter = true, keyPath = "btnText", required = false)
    String getBtnText();

    @XBridgeParamField(isGetter = true, keyPath = "nowTimestamp", required = true)
    String getNowTimestamp();

    @XBridgeParamField(isGetter = true, keyPath = "state", required = true)
    Number getState();
}
