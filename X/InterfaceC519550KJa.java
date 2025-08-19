package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC519550KJa extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "maxCount", required = false)
    Number getMaxCount();

    @XBridgeParamField(isGetter = true, keyPath = "maxVideoDuration", required = false)
    Number getMaxVideoDuration();

    @XBridgeParamField(isGetter = true, keyPath = "minVideoDuration", required = false)
    Number getMinVideoDuration();
}
