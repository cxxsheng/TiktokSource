package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KJL, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KJL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "album", nestedClassType = C0KKD.class, required = false)
    C0KKD getAlbum();

    @XBridgeParamField(isGetter = true, keyPath = "basic", nestedClassType = C0KIX.class, required = true)
    C0KIX getBasic();

    @XBridgeParamField(isGetter = true, keyPath = "edit", nestedClassType = C0KKX.class, required = false)
    C0KKX getEdit();
}
