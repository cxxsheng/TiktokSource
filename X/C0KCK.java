package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KCK, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KCK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "shareInfo", required = true)
    Map<String, Object> getShareInfo();
}
