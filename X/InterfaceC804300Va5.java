package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Va5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804300Va5 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();

    @XBridgeParamField(isGetter = false, keyPath = "type", required = false)
    void setType(String str);
}
