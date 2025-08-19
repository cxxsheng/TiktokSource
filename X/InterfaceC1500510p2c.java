package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0p2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1500510p2c extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "base64", required = false)
    String getBase64();

    @XBridgeParamField(isGetter = false, keyPath = "base64", required = false)
    void setBase64(String str);
}
