package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0dct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061720dct extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "inputConfig", nestedClassType = InterfaceC1061760dcx.class, required = false)
    InterfaceC1061760dcx getInputConfig();

    @XBridgeParamField(isGetter = true, keyPath = "longPressPanel", primitiveClassType = String.class, required = false)
    List<String> getLongPressPanel();

    @XBridgeParamField(isGetter = true, keyPath = "needDisplayHeader", required = false)
    Boolean getNeedDisplayHeader();

    @XBridgeParamField(isGetter = true, keyPath = "panelCoreContentConfig", required = false)
    String getPanelCoreContentConfig();

    @XBridgeParamField(isGetter = true, keyPath = "showDefaultHeader", required = false)
    Boolean getShowDefaultHeader();

    @XBridgeParamField(isGetter = true, keyPath = "showInDialog", required = false)
    Boolean getShowInDialog();
}
