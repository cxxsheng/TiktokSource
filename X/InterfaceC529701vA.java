package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.01vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC529701vA extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "context", required = false)
    Map<String, Object> getContext();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = false)
    String getUrl();
}
