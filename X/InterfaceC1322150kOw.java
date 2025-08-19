package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0kOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1322150kOw extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "addictionInfo", required = true)
    String getAddictionInfo();

    @XBridgeParamField(isGetter = false, keyPath = "addictionInfo", required = true)
    void setAddictionInfo(String str);
}
