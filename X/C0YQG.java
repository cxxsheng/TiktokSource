package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0YQG, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YQG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "index", required = true)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "offset", required = true)
    Number getOffset();

    @XBridgeParamField(isGetter = true, keyPath = "isAuto", required = true)
    boolean isAuto();
}
