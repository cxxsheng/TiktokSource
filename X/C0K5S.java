package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0K5S, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5S extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageList", nestedClassType = InterfaceC515930K5c.class, required = true)
    List<InterfaceC515930K5c> getImageList();

    @XBridgeParamField(isGetter = false, keyPath = "imageList", nestedClassType = InterfaceC515930K5c.class, required = true)
    void setImageList(List<? extends InterfaceC515930K5c> list);
}
