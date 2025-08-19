package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18M7, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18M7 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "accessKeyId", required = true)
    String getAccessKeyId();

    @XBridgeParamField(isGetter = true, keyPath = "hostName", required = true)
    String getHostName();

    @XBridgeParamField(isGetter = true, keyPath = "secretAccessKey", required = true)
    String getSecretAccessKey();

    @XBridgeParamField(isGetter = true, keyPath = "serviceId", required = true)
    String getServiceId();

    @XBridgeParamField(isGetter = true, keyPath = "sessionToken", required = true)
    String getSessionToken();
}
