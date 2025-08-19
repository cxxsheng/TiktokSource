package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Kmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC531840Kmh extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorInfo", nestedClassType = InterfaceC531850Kmi.class, required = false)
    InterfaceC531850Kmi getErrorInfo();

    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = true)
    String getTraceId();

    @XBridgeParamField(isGetter = true, keyPath = "videoInfo", nestedClassType = InterfaceC531880Kml.class, required = false)
    InterfaceC531880Kml getVideoInfo();

    @XBridgeParamField(isGetter = false, keyPath = "errorInfo", nestedClassType = InterfaceC531850Kmi.class, required = false)
    void setErrorInfo(InterfaceC531850Kmi interfaceC531850Kmi);

    @XBridgeParamField(isGetter = false, keyPath = "traceId", required = true)
    void setTraceId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "videoInfo", nestedClassType = InterfaceC531880Kml.class, required = false)
    void setVideoInfo(InterfaceC531880Kml interfaceC531880Kml);
}
