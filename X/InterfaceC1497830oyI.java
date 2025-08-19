package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0oyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497830oyI extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isUpdateSuccess", required = true)
    Number isUpdateSuccess();

    @XBridgeParamField(isGetter = false, keyPath = "isUpdateSuccess", required = true)
    void setUpdateSuccess(Number number);
}
