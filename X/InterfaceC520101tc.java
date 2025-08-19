package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.01tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC520101tc extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "input_hint", required = false)
    String getInputHint();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();
}
