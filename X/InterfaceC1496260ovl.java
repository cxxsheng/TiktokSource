package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0ovl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496260ovl extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "android_use_high_quality", required = false)
    Boolean getAndroidUseHighQuality();

    @XBridgeParamField(isGetter = true, keyPath = "description_list", primitiveClassType = String.class, required = false)
    List<String> getDescriptionList();

    @XBridgeParamField(isGetter = true, keyPath = "drag_dismiss", required = false)
    Boolean getDragDismiss();

    @XBridgeParamField(isGetter = true, keyPath = "enable_shield", required = false)
    Boolean getEnableShield();

    @XBridgeParamField(isGetter = true, keyPath = "images", primitiveClassType = String.class, required = true)
    List<String> getImages();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = false)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "loop", required = false)
    Boolean getLoop();

    @XBridgeParamField(isGetter = true, keyPath = "lynx_height", required = false)
    Number getLynxHeight();

    @XBridgeParamField(isGetter = true, keyPath = "lynx_url", required = false)
    String getLynxUrl();

    @XBridgeParamField(isGetter = true, keyPath = "needDownload", required = false)
    Number getNeedDownload();

    @XBridgeParamField(isGetter = true, keyPath = "openType", required = false)
    String getOpenType();

    @XBridgeParamField(isGetter = true, keyPath = "present_over_full_screen", required = false)
    Boolean getPresentOverFullScreen();

    @XBridgeParamField(isGetter = true, keyPath = "show_close_button", required = false)
    Boolean getShowCloseButton();

    @XBridgeParamField(isGetter = true, keyPath = "thumb_images", primitiveClassType = String.class, required = false)
    List<String> getThumbImages();

    @XBridgeParamField(isGetter = true, keyPath = "tracker_data", required = false)
    String getTrackerData();

    @XBridgeParamField(isGetter = true, keyPath = "uniqueId", required = false)
    String getUniqueId();
}
