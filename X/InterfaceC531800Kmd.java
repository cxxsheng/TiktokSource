package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0Kmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC531800Kmd extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "accessKeyId", required = true)
    String getAccessKeyId();

    @XBridgeParamField(isGetter = true, keyPath = "hostName", required = true)
    String getHostName();

    @XBridgeParamField(isGetter = true, keyPath = "secretAccessKey", required = true)
    String getSecretAccessKey();

    @XBridgeParamField(isGetter = true, keyPath = "sessionToken", required = true)
    String getSessionToken();

    @XBridgeParamField(isGetter = true, keyPath = "spaceName", required = true)
    String getSpaceName();
}
