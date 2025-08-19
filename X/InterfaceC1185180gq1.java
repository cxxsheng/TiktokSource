package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0gq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1185180gq1 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "host", required = false)
    String getHost();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    String getPath();
}
