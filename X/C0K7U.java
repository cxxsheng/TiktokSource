package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K7U, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K7U extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "success", required = true)
    Boolean getSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "success", required = true)
    void setSuccess(Boolean bool);
}
