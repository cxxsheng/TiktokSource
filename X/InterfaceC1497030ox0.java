package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ox0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497030ox0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isOpenSuccess", required = false)
    Boolean isOpenSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "isOpenSuccess", required = false)
    void setOpenSuccess(Boolean bool);
}
