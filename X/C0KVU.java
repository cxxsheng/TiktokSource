package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KVU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KVU extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeListPath", required = false)
    String getAwemeListPath();

    @XBridgeParamField(isGetter = true, keyPath = "cacheKey", required = false)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "shareAwemeList", required = false)
    Boolean getShareAwemeList();
}
