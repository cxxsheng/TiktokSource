package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KAX, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KAX extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = true)
    String getMsg();

    @XBridgeParamField(isGetter = true, keyPath = "uploadId", required = true)
    String getUploadId();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = true)
    void setMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uploadId", required = true)
    void setUploadId(String str);
}
