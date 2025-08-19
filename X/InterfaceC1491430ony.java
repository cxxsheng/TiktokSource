package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0ony, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491430ony extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enable_download", required = false)
    Boolean getEnable_download();

    @XBridgeParamField(isGetter = true, keyPath = "enable_drag_dismiss", required = false)
    Boolean getEnable_drag_dismiss();

    @XBridgeParamField(isGetter = true, keyPath = "enable_loop", required = false)
    Boolean getEnable_loop();

    @XBridgeParamField(isGetter = true, keyPath = "image_url_list", primitiveClassType = String.class, required = true)
    List<String> getImage_url_list();

    @XBridgeParamField(isGetter = true, keyPath = "position", required = false)
    Number getPosition();

    @XBridgeParamField(isGetter = true, keyPath = "size", required = false)
    Number getSize();

    @XBridgeParamField(isGetter = true, keyPath = "title_list", primitiveClassType = String.class, required = false)
    List<String> getTitle_list();
}
