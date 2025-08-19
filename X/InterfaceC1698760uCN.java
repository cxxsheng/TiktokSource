package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0uCN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1698760uCN extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeModel", required = true)
    Map<String, Object> getAwemeModel();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = true)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = false, keyPath = "awemeModel", required = true)
    void setAwemeModel(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "logParams", required = true)
    void setLogParams(Map<String, ? extends Object> map);
}
