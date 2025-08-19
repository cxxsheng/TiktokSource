package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Nw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC614090Nw4 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "sub_code", required = false)
    Number getSubCode();

    @XBridgeParamField(isGetter = false, keyPath = "sub_code", required = false)
    void setSubCode(Number number);
}
