package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497630oxy extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "text", required = false)
    String getText();

    @XBridgeParamField(isGetter = false, keyPath = "text", required = false)
    void setText(String str);
}
