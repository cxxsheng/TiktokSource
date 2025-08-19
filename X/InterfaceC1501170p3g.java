package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0p3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1501170p3g extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "headers", required = false)
    Map<String, Object> getHeaders();

    @XBridgeParamField(isGetter = true, keyPath = "host", required = false)
    String getHost();

    @XBridgeParamField(isGetter = true, keyPath = "notifyEventName", required = true)
    String getNotifyEventName();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "uniqueId", required = true)
    String getUniqueId();
}
