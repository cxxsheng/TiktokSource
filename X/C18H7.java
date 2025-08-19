package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18H7, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18H7 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "sliceSize", required = false)
    Number getSliceSize();

    @XBridgeParamField(isGetter = true, keyPath = "socketNum", required = false)
    Number getSocketNum();

    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = false)
    String getTraceId();
}
