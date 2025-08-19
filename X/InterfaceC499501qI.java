package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC499501qI extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "featureSequence", required = true)
    Map<String, Object> getFeatureSequence();

    @XBridgeParamField(isGetter = false, keyPath = "featureSequence", required = true)
    void setFeatureSequence(Map<String, ? extends Object> map);
}
