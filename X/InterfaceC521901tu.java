package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC521901tu extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "event", required = true)
    String getEvent();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Object getParams();
}
