package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0f7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1119310f7m extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "info", required = true)
    String getInfo();

    @XBridgeParamField(isGetter = true, keyPath = "signalSource", required = true)
    String getSignalSource();

    @XBridgeParamField(isGetter = false, keyPath = "info", required = true)
    void setInfo(String str);

    @XBridgeParamField(isGetter = false, keyPath = "signalSource", required = true)
    void setSignalSource(String str);
}
