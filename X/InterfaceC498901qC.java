package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC498901qC extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = false, keyPath = "data", required = true)
    void setData(Map<String, ? extends Object> map);
}
