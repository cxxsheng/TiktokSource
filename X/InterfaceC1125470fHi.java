package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1125470fHi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bid", required = false)
    String getBid();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
