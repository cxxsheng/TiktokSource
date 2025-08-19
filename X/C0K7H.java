package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K7H, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K7H extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = false)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = false)
    String getMsg();

    @XBridgeParamField(isGetter = true, keyPath = "result", required = false)
    String getResult();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = false)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = false)
    void setMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "result", required = false)
    void setResult(String str);
}
