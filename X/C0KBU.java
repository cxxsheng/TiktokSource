package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KBU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KBU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    String getData();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();
}
