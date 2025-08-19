package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0f6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1118620f6f extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "app_widget_key", required = true)
    String getAppWidgetKey();

    @XBridgeParamField(isGetter = true, keyPath = "bind_alasrc", required = false)
    String getBindAlasrc();

    @XBridgeParamField(isGetter = true, keyPath = "desktop_guide_description", required = false)
    String getDesktopGuideDescription();

    @XBridgeParamField(isGetter = true, keyPath = "desktop_guide_pic", required = false)
    String getDesktopGuidePic();

    @XBridgeParamField(isGetter = true, keyPath = "desktop_guide_resource", required = false)
    String getDesktopGuideResource();

    @XBridgeParamField(isGetter = true, keyPath = "desktop_guide_title", required = false)
    String getDesktopGuideTitle();

    @XBridgeParamField(isGetter = true, keyPath = "desktopSignalInfos", primitiveClassType = String.class, required = false)
    List<String> getDesktopSignalInfos();
}
