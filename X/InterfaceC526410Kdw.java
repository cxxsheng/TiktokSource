package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0Kdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC526410Kdw extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "isGenerateNow", required = false)
    Boolean isGenerateNow();

    @XBridgeParamField(isGetter = false, keyPath = "data", required = true)
    void setData(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "isGenerateNow", required = false)
    void setGenerateNow(Boolean bool);
}
