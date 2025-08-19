package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0fAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1121170fAm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "page", required = true)
    String getPage();

    @XBridgeParamField(isGetter = true, keyPath = "schemas", primitiveClassType = String.class, required = false)
    List<String> getSchemas();

    @XBridgeParamField(isGetter = true, keyPath = "useSettings", required = true)
    boolean getUseSettings();
}
