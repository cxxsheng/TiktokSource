package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0qr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1570280qr9 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessInfo", required = true)
    Map<String, Object> getBusinessInfo();

    @XBridgeParamField(isGetter = true, keyPath = "openURL", required = true)
    String getOpenURL();

    @XBridgeParamField(isGetter = true, keyPath = "refer", required = false)
    String getRefer();

    @XBridgeParamField(isGetter = true, keyPath = "tag", required = false)
    String getTag();
}
