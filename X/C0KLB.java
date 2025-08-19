package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KLB, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KLB extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "maxVideoCount", required = false)
    Number getMaxVideoCount();

    @XBridgeParamField(isGetter = true, keyPath = "maxVideoDuration", required = false)
    Number getMaxVideoDuration();

    @XBridgeParamField(isGetter = true, keyPath = "minVideoDuration", required = false)
    Number getMinVideoDuration();
}
