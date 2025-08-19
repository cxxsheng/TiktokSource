package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0dd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061800dd1 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "referString", required = false)
    String getReferString();

    @XBridgeParamField(isGetter = true, keyPath = "stickerModel", required = true)
    Map<String, Object> getStickerModel();
}
