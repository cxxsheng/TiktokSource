package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KIK, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KIK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientServerExtra", required = false)
    String getClientServerExtra();

    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "query", required = true)
    String getQuery();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();
}
