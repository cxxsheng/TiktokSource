package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18FQ, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18FQ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "context_params", nestedClassType = C18FS.class, required = true)
    C18FS getContextParams();

    @XBridgeParamField(isGetter = true, keyPath = "event_params", required = true)
    Map<String, Object> getEventParams();

    @XBridgeParamField(isGetter = true, keyPath = "req_params", nestedClassType = C18FP.class, required = true)
    C18FP getReqParams();

    @XBridgeParamField(isGetter = true, keyPath = "show_toast", required = false)
    Boolean getShowToast();
}
