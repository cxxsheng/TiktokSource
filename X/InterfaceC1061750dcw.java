package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0dcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061750dcw extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "albumPickerConfig", required = false)
    Map<String, Object> getAlbumPickerConfig();

    @XBridgeParamField(isGetter = true, keyPath = "elementDisplayConfig", primitiveClassType = String.class, required = false)
    List<String> getElementDisplayConfig();

    @XBridgeParamField(isGetter = true, keyPath = "inputTextConfig", required = false)
    Map<String, Object> getInputTextConfig();

    @XBridgeParamField(isGetter = true, keyPath = "showInDialog", required = false)
    Boolean getShowInDialog();
}
