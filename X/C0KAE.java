package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KAE, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KAE extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "header", required = true)
    Map<String, Object> getHeader();
}
