package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.1GRA, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GRA extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "globalProps", required = false)
    Map<String, Object> getGlobalProps();

    @XBridgeParamField(isGetter = true, keyPath = "initialData", required = false)
    Map<String, Object> getInitialData();
}
