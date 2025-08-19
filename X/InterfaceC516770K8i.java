package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0K8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516770K8i extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "log_params", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "music_info", required = true)
    Map<String, Object> getMusicInfo();
}
