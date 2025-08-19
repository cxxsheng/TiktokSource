package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC519280KHz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();

    @XBridgeParamField(isGetter = true, keyPath = "searchType", required = false)
    String getSearchType();

    @XBridgeParamField(isGetter = true, keyPath = "server_extra_params", required = false)
    Map<String, Object> getServerExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();
}
