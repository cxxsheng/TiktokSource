package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520890KOe extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "accessKeyID", required = true)
    String getAccessKeyID();

    @XBridgeParamField(isGetter = true, keyPath = "secretKeyID", required = true)
    String getSecretKeyID();

    @XBridgeParamField(isGetter = true, keyPath = "sessionToken", required = true)
    String getSessionToken();

    @XBridgeParamField(isGetter = true, keyPath = "spaceName", required = true)
    String getSpaceName();
}
