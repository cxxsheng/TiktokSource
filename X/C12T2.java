package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.12T2, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12T2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extension", required = false)
    String getExtension();

    @XBridgeParamField(isGetter = true, keyPath = "res_id", required = false)
    String getResId();

    @XBridgeParamField(isGetter = true, keyPath = "res_url", required = false)
    String getResUrl();
}
