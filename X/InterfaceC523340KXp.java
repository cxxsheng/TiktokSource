package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC523340KXp extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "colorStr", required = true)
    String getColorStr();

    @XBridgeParamField(isGetter = false, keyPath = "colorStr", required = true)
    void setColorStr(String str);
}
