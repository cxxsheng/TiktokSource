package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0ful, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1149680ful extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "apps_info", nestedClassType = InterfaceC1149690fum.class, required = true)
    Map<String, InterfaceC1149690fum> getApps_info();

    @XBridgeParamField(isGetter = false, keyPath = "apps_info", nestedClassType = InterfaceC1149690fum.class, required = true)
    void setApps_info(Map<String, ? extends InterfaceC1149690fum> map);
}
