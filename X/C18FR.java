package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18FR, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18FR extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    String getCode();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = true)
    String getMsg();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(String str);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = true)
    void setMsg(String str);
}
