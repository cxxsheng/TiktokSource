package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.029Z, reason: invalid class name */
/* loaded from: classes.dex */
public interface C029Z extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cacheData", required = false)
    String getCacheData();

    @XBridgeParamField(isGetter = false, keyPath = "cacheData", required = false)
    void setCacheData(String str);
}
