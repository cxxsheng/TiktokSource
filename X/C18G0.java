package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18G0, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18G0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "displayName", required = true)
    String getDisplayName();

    @XBridgeParamField(isGetter = false, keyPath = "displayName", required = true)
    void setDisplayName(String str);
}
