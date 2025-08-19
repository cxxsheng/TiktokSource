package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0f7C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1118950f7C extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "installNameList", nestedClassType = InterfaceC1118960f7D.class, required = true)
    List<InterfaceC1118960f7D> getInstallNameList();
}
