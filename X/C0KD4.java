package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KD4, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KD4 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "event", required = true)
    String getEvent();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Object getParams();
}
