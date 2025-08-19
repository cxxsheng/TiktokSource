package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K68, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K68 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extension", required = false)
    String getExtension();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
