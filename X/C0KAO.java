package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KAO, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KAO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "music_info", required = true)
    Map<String, Object> getMusicInfo();
}
