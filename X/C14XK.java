package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.14XK, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XK extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageList", nestedClassType = C14XO.class, required = false)
    List<C14XO> getImageList();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();

    @XBridgeParamField(isGetter = false, keyPath = "imageList", nestedClassType = C14XO.class, required = false)
    void setImageList(List<? extends C14XO> list);

    @XBridgeParamField(isGetter = false, keyPath = "type", required = true)
    void setType(Number number);
}
