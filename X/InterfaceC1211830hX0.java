package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1211830hX0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "detail", required = false)
    String getDetail();

    @XBridgeParamField(isGetter = false, keyPath = "detail", required = false)
    void setDetail(String str);
}
