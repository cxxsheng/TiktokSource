package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.coremedia.iso.boxes.UserBox;

@XBridgeParamModel
/* renamed from: X.0xXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1827370xXo extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "business_extra", required = true)
    String getBusinessExtra();

    @XBridgeParamField(isGetter = true, keyPath = "call_page_schema", required = true)
    String getCallPageSchema();

    @XBridgeParamField(isGetter = true, keyPath = "default_icon_url", required = true)
    String getDefaultIconUrl();

    @XBridgeParamField(isGetter = true, keyPath = "im_schema", required = true)
    String getImSchema();

    @XBridgeParamField(isGetter = true, keyPath = "numpad_schema", required = true)
    String getNumpadSchema();

    @XBridgeParamField(isGetter = true, keyPath = UserBox.TYPE, required = true)
    String getUuid();
}
