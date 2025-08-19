package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.14WK, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14WK extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "keepRatio", required = false)
    Boolean getKeepRatio();

    @XBridgeParamField(isGetter = true, keyPath = "quality", required = false)
    Number getQuality();

    @XBridgeParamField(isGetter = true, keyPath = "targetHeight", required = false)
    Number getTargetHeight();

    @XBridgeParamField(isGetter = true, keyPath = "targetWidth", required = false)
    Number getTargetWidth();
}
