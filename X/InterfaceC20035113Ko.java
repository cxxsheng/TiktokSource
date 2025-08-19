package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.13Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20035113Ko extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "install_event", nestedClassType = InterfaceC20034713Kk.class, required = false)
    InterfaceC20034713Kk getInstallEvent();

    @XBridgeParamField(isGetter = true, keyPath = "monitor_scene", required = true)
    String getMonitorScene();

    @XBridgeParamField(isGetter = true, keyPath = "zlink_extra", required = false)
    Map<String, Object> getZlinkExtra();

    @XBridgeParamField(isGetter = true, keyPath = "zlink_url", required = true)
    String getZlinkUrl();
}
