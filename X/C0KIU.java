package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KIU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KIU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchorInfo", required = false)
    Map<String, Object> getAnchorInfo();

    @XBridgeParamField(isGetter = true, keyPath = "imagePath", required = true)
    String getImagePath();
}
