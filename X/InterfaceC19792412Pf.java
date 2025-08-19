package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.12Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19792412Pf extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "icon_url", required = false)
    String getIconUrl();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "monitor_scene", required = true)
    String getMonitorScene();

    @XBridgeParamField(isGetter = true, keyPath = "open_url", required = false)
    String getOpenUrl();

    @XBridgeParamField(isGetter = true, keyPath = "progress", required = false)
    Number getProgress();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "icon_url", required = false)
    void setIconUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "monitor_scene", required = true)
    void setMonitorScene(String str);

    @XBridgeParamField(isGetter = false, keyPath = "open_url", required = false)
    void setOpenUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "progress", required = false)
    void setProgress(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);
}
