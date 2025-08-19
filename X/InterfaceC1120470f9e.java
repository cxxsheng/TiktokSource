package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0f9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1120470f9e extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "eventEnterFrom", required = false)
    String getEventEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "installName", required = true)
    String getInstallName();

    @XBridgeParamField(isGetter = true, keyPath = "triggerEnterFrom", required = false)
    String getTriggerEnterFrom();
}
