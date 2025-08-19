package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0gqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185450gqS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bcm", required = false)
    Map<String, Object> getBcm();

    @XBridgeParamField(isGetter = true, keyPath = "btm", required = false)
    String getBtm();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
