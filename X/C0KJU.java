package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KJU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KJU extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageEditable", required = false)
    Boolean getImageEditable();

    @XBridgeParamField(isGetter = true, keyPath = "livePhotoEditable", required = false)
    Boolean getLivePhotoEditable();

    @XBridgeParamField(isGetter = true, keyPath = "videoEditable", required = false)
    Boolean getVideoEditable();
}
