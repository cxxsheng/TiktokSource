package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0Kme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC531810Kme extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "sliceSize", required = false)
    Number getSliceSize();

    @XBridgeParamField(isGetter = true, keyPath = "socketNum", required = false)
    Number getSocketNum();

    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = false)
    String getTraceId();
}
