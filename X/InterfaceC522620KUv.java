package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522620KUv extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "size", required = true)
    Number getSize();

    @XBridgeParamField(isGetter = true, keyPath = "tempFilePath", required = true)
    String getTempFilePath();

    @XBridgeParamField(isGetter = false, keyPath = "size", required = true)
    void setSize(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "tempFilePath", required = true)
    void setTempFilePath(String str);
}
