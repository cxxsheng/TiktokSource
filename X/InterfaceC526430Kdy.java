package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kdy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC526430Kdy extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conId", required = true)
    String getConId();

    @XBridgeParamField(isGetter = true, keyPath = "conShortId", required = true)
    String getConShortId();

    @XBridgeParamField(isGetter = true, keyPath = "isDeleteDataRefresh", required = false)
    Boolean isDeleteDataRefresh();

    @XBridgeParamField(isGetter = true, keyPath = "isSyncData", required = false)
    Boolean isSyncData();
}
