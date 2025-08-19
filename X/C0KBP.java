package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KBP, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KBP extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cardID", required = false)
    String getCardID();

    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();

    @XBridgeParamField(isGetter = true, keyPath = "searchType", required = false)
    String getSearchType();
}
