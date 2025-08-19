package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0VbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC805070VbK extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "needRawData", required = false)
    Boolean getNeedRawData();

    @XBridgeParamField(isGetter = true, keyPath = "platform", required = true)
    String getPlatform();
}
