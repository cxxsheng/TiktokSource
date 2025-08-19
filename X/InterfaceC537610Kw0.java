package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0Kw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC537610Kw0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "images", nestedClassType = InterfaceC537630Kw2.class, required = true)
    List<InterfaceC537630Kw2> getImages();

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    void setExtra(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "images", nestedClassType = InterfaceC537630Kw2.class, required = true)
    void setImages(List<? extends InterfaceC537630Kw2> list);
}
