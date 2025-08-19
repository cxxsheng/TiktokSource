package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K7Q, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K7Q extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "exist", required = true)
    Boolean getExist();

    @XBridgeParamField(isGetter = false, keyPath = "exist", required = true)
    void setExist(Boolean bool);
}
