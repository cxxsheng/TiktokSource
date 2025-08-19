package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.01w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC535101w2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "keys", nestedClassType = InterfaceC535301w4.class, required = true)
    List<InterfaceC535301w4> getKeys();
}
