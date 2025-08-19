package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.14WM, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14WM extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "reactId", required = true)
    String getReactId();

    @XBridgeParamField(isGetter = true, keyPath = "resultImageArray", nestedClassType = C14WQ.class, required = true)
    List<C14WQ> getResultImageArray();

    @XBridgeParamField(isGetter = false, keyPath = "reactId", required = true)
    void setReactId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "resultImageArray", nestedClassType = C14WQ.class, required = true)
    void setResultImageArray(List<? extends C14WQ> list);
}
