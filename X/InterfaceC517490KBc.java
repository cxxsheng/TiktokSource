package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517490KBc extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cardID", required = true)
    String getCardID();

    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    String getData();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();
}
