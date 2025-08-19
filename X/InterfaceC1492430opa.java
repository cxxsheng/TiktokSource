package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0opa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492430opa extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "cacheDuration", required = false)
    Number getCacheDuration();

    @XBridgeParamField(isGetter = true, keyPath = "pageStyleIsHalf", required = false)
    Boolean getPageStyleIsHalf();

    @XBridgeParamField(isGetter = true, keyPath = "platformType", required = true)
    Number getPlatformType();

    @XBridgeParamField(isGetter = true, keyPath = "poiBackendType", required = false)
    String getPoiBackendType();

    @XBridgeParamField(isGetter = true, keyPath = "smartPrefetchType", required = true)
    Number getSmartPrefetchType();
}
