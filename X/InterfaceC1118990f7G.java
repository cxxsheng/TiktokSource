package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0f7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1118990f7G extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "installName", required = true)
    String getInstallName();

    @XBridgeParamField(isGetter = true, keyPath = "installStyleType", required = true)
    String getInstallStyleType();

    @XBridgeParamField(isGetter = true, keyPath = "installType", required = true)
    String getInstallType();

    @XBridgeParamField(isGetter = true, keyPath = "rawData", required = true)
    String getRawData();

    @XBridgeParamField(isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "installName", required = true)
    void setInstallName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "installStyleType", required = true)
    void setInstallStyleType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "installType", required = true)
    void setInstallType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "rawData", required = true)
    void setRawData(String str);
}
