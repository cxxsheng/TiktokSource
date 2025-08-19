package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC533701vo extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "settings", required = true)
    Map<String, Object> getSettings();

    @XBridgeParamField(isGetter = false, keyPath = "settings", required = true)
    void setSettings(Map<String, ? extends Object> map);
}
