package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0onX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491160onX extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "android_use_high_quality", required = false)
    Boolean getAndroidUseHighQuality();

    @XBridgeParamField(isGetter = true, keyPath = "description_list", primitiveClassType = String.class, required = false)
    List<String> getDescription_list();

    @XBridgeParamField(isGetter = true, keyPath = "drag_dismiss", required = false)
    Boolean getDrag_dismiss();

    @XBridgeParamField(isGetter = true, keyPath = "enable_shield", required = false)
    Boolean getEnableShield();

    @XBridgeParamField(isGetter = true, keyPath = "images", primitiveClassType = String.class, required = true)
    List<String> getImages();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = false)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "loop", required = false)
    Boolean getLoop();

    @XBridgeParamField(isGetter = true, keyPath = "needDownload", required = false)
    Number getNeedDownload();

    @XBridgeParamField(isGetter = true, keyPath = "openType", required = false)
    String getOpenType();

    @XBridgeParamField(isGetter = true, keyPath = "show_close_button", required = false)
    Boolean getShow_close_button();

    @XBridgeParamField(isGetter = true, keyPath = "thumb_images", primitiveClassType = String.class, required = false)
    List<String> getThumb_images();

    @XBridgeParamField(isGetter = true, keyPath = "tracker_data", required = false)
    String getTracker_data();

    @XBridgeParamField(isGetter = true, keyPath = "uniqueId", required = false)
    String getUniqueId();
}
