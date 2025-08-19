package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.01un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC527401un extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();
}
