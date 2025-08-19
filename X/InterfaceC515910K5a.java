package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC515910K5a extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    String getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", required = true)
    void setData(String str);
}
