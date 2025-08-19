package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1218880hiN extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "detail", required = true)
    String getDetail();

    @XBridgeParamField(isGetter = false, keyPath = "detail", required = true)
    void setDetail(String str);
}
