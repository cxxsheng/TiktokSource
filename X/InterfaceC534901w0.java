package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01w0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC534901w0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "results", required = true)
    Map<String, Object> getResults();

    @XBridgeParamField(isGetter = false, keyPath = "results", required = true)
    void setResults(Map<String, ? extends Object> map);
}
