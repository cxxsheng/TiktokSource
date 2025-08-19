package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497480oxj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "countdownTime", required = false)
    Number getCountdownTime();

    @XBridgeParamField(isGetter = true, keyPath = "prefetchType", required = true)
    String getPrefetchType();

    @XBridgeParamField(isGetter = true, keyPath = "searchSchema", required = true)
    String getSearchSchema();
}
