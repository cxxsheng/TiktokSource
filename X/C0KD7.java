package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KD7, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KD7 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "log_params", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "music_info", required = true)
    Map<String, Object> getMusicInfo();
}
