package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K8X, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K8X extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "firstLineText", required = false)
    String getFirstLineText();

    @XBridgeParamField(isGetter = true, keyPath = "secondLineText", required = false)
    String getSecondLineText();
}
