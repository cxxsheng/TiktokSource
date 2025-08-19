package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC534180KqT extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cache_key", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "local_path", required = true)
    String getLocalPath();

    @XBridgeParamField(isGetter = false, keyPath = "cache_key", required = true)
    void setCacheKey(String str);

    @XBridgeParamField(isGetter = false, keyPath = "local_path", required = true)
    void setLocalPath(String str);
}
