package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1GR2, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GR2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweType", required = true)
    Number getAweType();

    @XBridgeParamField(isGetter = true, keyPath = "msgId", required = true)
    String getMsgId();

    @XBridgeParamField(isGetter = true, keyPath = "toStatus", required = true)
    Number getToStatus();

    @XBridgeParamField(isGetter = true, keyPath = "updateSchema", required = false)
    String getUpdateSchema();
}
