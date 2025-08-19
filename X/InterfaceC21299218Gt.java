package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.18Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21299218Gt extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorInfo", nestedClassType = InterfaceC21299318Gu.class, required = false)
    InterfaceC21299318Gu getErrorInfo();

    @XBridgeParamField(isGetter = true, keyPath = "imageInfos", nestedClassType = InterfaceC21298918Gq.class, required = false)
    List<InterfaceC21298918Gq> getImageInfos();

    @XBridgeParamField(isGetter = true, keyPath = "traceId", required = true)
    String getTraceId();

    @XBridgeParamField(isGetter = false, keyPath = "errorInfo", nestedClassType = InterfaceC21299318Gu.class, required = false)
    void setErrorInfo(InterfaceC21299318Gu interfaceC21299318Gu);

    @XBridgeParamField(isGetter = false, keyPath = "imageInfos", nestedClassType = InterfaceC21298918Gq.class, required = false)
    void setImageInfos(List<? extends InterfaceC21298918Gq> list);

    @XBridgeParamField(isGetter = false, keyPath = "traceId", required = true)
    void setTraceId(String str);
}
