package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21299818Gz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorInfo", nestedClassType = C18H0.class, required = false)
    C18H0 getErrorInfo();

    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = true)
    String getTraceId();

    @XBridgeParamField(isGetter = true, keyPath = "videoInfo", nestedClassType = InterfaceC21299718Gy.class, required = false)
    InterfaceC21299718Gy getVideoInfo();

    @XBridgeParamField(isGetter = false, keyPath = "errorInfo", nestedClassType = C18H0.class, required = false)
    void setErrorInfo(C18H0 c18h0);

    @XBridgeParamField(isGetter = false, keyPath = "traceId", required = true)
    void setTraceId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "videoInfo", nestedClassType = InterfaceC21299718Gy.class, required = false)
    void setVideoInfo(InterfaceC21299718Gy interfaceC21299718Gy);
}
