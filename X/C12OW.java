package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.12OW, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12OW extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);
}
