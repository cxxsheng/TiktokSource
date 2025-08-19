package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497330oxU extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "statusFontMode", required = true)
    String getStatusFontMode();

    @XBridgeParamField(isGetter = false, keyPath = "statusFontMode", required = true)
    void setStatusFontMode(String str);
}
