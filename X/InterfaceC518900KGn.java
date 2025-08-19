package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518900KGn extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "image_infos", nestedClassType = InterfaceC526310Kdm.class, required = true)
    List<InterfaceC526310Kdm> getImageInfos();

    @XBridgeParamField(isGetter = false, keyPath = "image_infos", nestedClassType = InterfaceC526310Kdm.class, required = true)
    void setImageInfos(List<? extends InterfaceC526310Kdm> list);
}
