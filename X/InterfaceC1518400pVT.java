package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0pVT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1518400pVT extends XBaseParamModel {
    @XBridgeStringEnum(option = {"readOnly", "readWrite", "writeOnly"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "accessLevel", required = false)
    String getAccessLevel();

    @XBridgeStringEnum(option = {"calendar", "camera", "contacts", "fine_location", "location", "microphone", "notification", "photoAlbum", "read_calendar", "vibrate", "write_calendar"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "permission", required = true)
    String getPermission();

    @XBridgeParamField(isGetter = true, keyPath = "showAlert", required = false)
    Boolean getShowAlert();
}
